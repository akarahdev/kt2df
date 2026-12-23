import abc
import json
from abc import abstractmethod
from dataclasses import dataclass
from typing import Sequence

ACTION_DUMP_FILE_NAME: str = "resources/codeslots_actiondump_9_1.json"

type Permute[T] = list[list[T]]
type SlotSet = list[Slot]
type ParamSet = list[FuncParam]

def get_action_dump() -> dict:
    with open(ACTION_DUMP_FILE_NAME) as f:
        return json.loads(f.read())

type_map = {
    "NUMBER": "Number",
    "TEXT": "String",
    "COMPONENT": "Text",
    "LOCATION": "Location",
    "VECTOR": "Vector",
    "BLOCK": "String",
    "ENTITY_TYPE": "Item",
    "POTION": "PotionEffect",
    "VARIABLE": "Any",
    "ANY_TYPE": "Any",
    "PARTICLE": "ParticleEffect",
    "ITEM": "Item",
    "LIST": "DfList",
    "DICT": "DfDict",
    "SOUND": "Sound",
    "BYTE": "Byte",
    "PROJECTILE": "Item",
    "SPAWN_EGG": "Item",
    "DIALOG": "Dialog",
    "BLOCK_TAG": "String",
    "VEHICLE": "Item"
}

code_block_map = {
    "PLAYER ACTION": "playerAction",
    "ENTITY ACTION": "entityAction",
    "GAME ACTION": "gameAction",
    "IF PLAYER": "ifPlayer",
    "IF ENTITY": "ifEntity",
    "IF GAME": "ifGame",
    "IF VARIABLE": "ifVar",
    "SET VARIABLE": "setVar",
    "SELECT OBJECT": "selectObject",
    "CONTROL": "control"
}

class Slot(abc.ABC):
    id: int

    @staticmethod
    def parse_slot_set(raw_slots: list[dict]) -> SlotSet:
        real_slots = []
        for slot in raw_slots:
            if slot["type"] == "static":
                continue

            try:
                real_slot = Slot.from_dict(slot)
                real_slots.append(real_slot)
            except KeyError as k:
                pass
        return real_slots

    @staticmethod
    def from_dict(value: dict) -> Slot:
        match value["type"]:
            case "tag":
                return Tag(value["id"], value["tag"])
            case "single":
                return Singleton(value["id"], value["argument"]["type"])
            case "plural":
                return Plural(value["id"], value["argument"]["type"], value["minimumLength"])
            case "or":
                variant_set = []
                variants = value["variants"]
                for variant in variants:
                    raw_slots = variant["slots"]
                    slot_set = Slot.parse_slot_set(raw_slots)
                    variant_set.append(slot_set)
                return Variant(variant_set)
            case "static":
                raise FileNotFoundError("static should be unreachable")
            case _:
                raise FileNotFoundError(value["type"])

    @abstractmethod
    def permutation_options(self) -> Permute[FuncParam]:
        pass


@dataclass
class Singleton(Slot):
    id: int
    argtype: str

    def __init__(self, id: int, argtype: str):
        self.id = id
        self.argtype = argtype

    def permutation_options(self) -> Permute[FuncParam]:
        return [
            [
                FuncParam(
                    self.id,
                    f"single{self.id}",
                    self.argtype,
                    f"s{self.argtype[0].lower()}",
                    self
                )
            ]
        ]

@dataclass
class Plural(Slot):
    id: int
    argtype: str
    minlen: int

    def __init__(self, id: int, argtype: str, minlen: int):
        self.id = id
        self.argtype = argtype
        self.minlen = minlen

    def permutation_options(self) -> Permute[FuncParam]:
        options: Permute[FuncParam] = []
        for permutation_idx in range(self.minlen, self.minlen + 3):
            current_choice: ParamSet = []
            for arg in range(0, permutation_idx):
                current_choice.append(FuncParam(
                    self.id,
                    f"plural_{self.id}_{arg}",
                    self.argtype,
                    f"p{permutation_idx}",
                    self
                ))
            options.append(current_choice)
        return options

@dataclass
class Static(Slot):
    def permutation_options(self) -> Permute[FuncParam]:
        return []

@dataclass
class Tag(Slot):
    id: int
    name: str

    def __init__(self, id: int, name: str):
        self.id = id
        self.name = name

    def permutation_options(self) -> Permute[FuncParam]:
        return [
            [
                FuncParam(
                    self.id,
                    f"tag{self.id}",
                    "TEXT",
                    f"t",
                    self
                )
            ]
        ]

@dataclass
class Variant(Slot):
    variants: list[SlotSet]

    def __init__(self, variants: list[SlotSet]):
        self.variants = list(filter(lambda x: x is not None, variants))

    def permutation_options(self) -> Permute[FuncParam]:
        perms: Permute[FuncParam] = []

        for variant in self.variants:
            variant_options: list[Permute[FuncParam]] = list(map(lambda x: x.permutation_options(), variant))
            for combo in permute(variant_options):
                perms.append([param for param_set in combo for param in param_set])

        return perms

@dataclass
class FuncSignature:
    codeblock: str
    action_name: str
    params: ParamSet
    returns: str

    def __init__(self, codeblock: str, action_name: str, params: ParamSet):
        self.codeblock = codeblock
        self.action_name = action_name
        self.params = params.copy()
        self.returns = "Unit"
        for param in self.params:
            if isinstance(param.slot, Singleton) and param.type == "VARIABLE":
                self.returns = "T"
                param.return_in = True

    def func_name(self) -> str:
        return f"{sanitize_name(self.codeblock)}_{sanitize_name(self.action_name)}_{collect_symbols(self.params)}"

    def to_external_signature(self) -> str:
        func_name = self.func_name()
        signature = collect_kotlin_sig(self.params)
        if self.returns == "Unit":
            return f"external fun {func_name}({signature})"
        else:
            return f"external fun <T> {func_name}({signature}): T"

    def register_generation(self) -> str:
        intrinsic_name = f"diamondfire.intrinsics.codeblocks.{self.func_name()}"

        out_str = ""
        out_str += f'\n    register("{intrinsic_name}") {{'

        out_str += f'\n        {code_block_map[self.codeblock]}("{self.action_name}") {{'
        pidx = 0
        param_iter = ListIter(self.params)
        try:
            while True:
                param = param_iter.next()
                if isinstance(param.slot, Singleton):
                    out_str += '\n            '
                    if not param.return_in:
                        out_str += f'singleton("{param.slot.id}", params[{pidx}])'
                    else:
                        out_str += f'singleton("{param.slot.id}", returnIn)'

                if isinstance(param.slot, Plural):
                    out_str += '\n            '
                    out_str += f'plural("{param.slot.id}", listOf(params[{pidx}]'
                    pidx += 1
                    while True:
                        peeking = param_iter.peek()
                        if peeking is not None and isinstance(peeking.slot, Plural):
                            _ = param_iter.next()
                            out_str += f', params[{pidx}]'
                            pidx += 1
                        else:
                            out_str += '))'
                            break


                if isinstance(param.slot, Tag):
                    out_str += '\n            '
                    out_str += f'singleton("{param.slot.id}", BlockTag("{param.slot.name}", params[{pidx}]))'
                pidx += 1
        except StopIteration:
            pass

        out_str += '\n        }'
        out_str += '\n    }'

        return out_str

@dataclass
class ListIter[T]:
    idx: int
    val: list[T]

    def __init__(self, val: list[T]):
        self.val = val
        self.idx = 0

    def next(self) -> T:
        try:
            tmp = self.val[self.idx]
            self.idx += 1
            return tmp
        except IndexError:
            raise StopIteration()

    def peek(self) -> T | None:
        try:
            return self.val[self.idx]
        except IndexError:
            return None

@dataclass
class FuncParam:
    # corresponding code slot id
    id: int
    # name of the param
    name: str
    # kotlin type of the param
    type: str
    # symbol for the function name to avoid overloading
    symbol: str
    # corresponding code slot
    slot: Slot
    # handled by func sig
    return_in: bool

    def __init__(self, id: int, name: str, ty: str, symbol: str, slot: Slot):
        self.id = id
        self.name = name
        self.type = ty
        self.symbol = symbol
        self.slot = slot
        self.return_in = False




def main():
    action_dump = get_action_dump()
    actions = action_dump["actions"]

    cnt = 0
    for action in actions:
        block = action["codeblockName"]

        if block in ["REPEAT", "CALL FUNCTION", "FUNCTION",
                     "PROCESS", "START PROCESS",
                     "PLAYER EVENT", "ENTITY EVENT", "GAME EVENT"]:
            continue

        if "legacyReplacement" in action:
            continue

        raw_slots: list[dict] = action["slots"]
        real_slots = Slot.parse_slot_set(raw_slots)

        # print(f"{action["codeblockName"]} {action["name"].strip()} {real_slots}")

        permset = []
        for slot in real_slots:
            permset.append(slot.permutation_options())

        # print(permset)
        print_signatures(action, permset)
        print()

        cnt += 1

# wtaf is this
def permute[T](l: list[list[T]]) -> list[list[T]]:
    if len(l) == 0: return []
    if len(l) == 1: return [[i] for i in (l[0] if isinstance(l[0], list) else l)]
    return [[i] + j for i in (l[0] if isinstance(l[0], list) else [l[0]]) for j in permute(l[1:])]

def collect_symbols(set: ParamSet) -> str:
    sb = ""
    for param in set:
        sb += param.symbol
    return sb

def sanitize_name(name: str) -> str:
    return (name.replace("+", "plus")
            .replace("-", "minus")
            .replace("/", "slash")
            .replace("%", "mod")
            .replace("!", "not")
            .replace("=", "eq"))


def collect_kotlin_sig(set: ParamSet) -> str:
    out = []
    for param in set:
        out.append(f"{param.name}: {type_map[param.type]}")
    return ", ".join(out)

def print_signatures(action: dict, sets: list[Permute[FuncParam]]):
    if len(sets) == 0:
        signature = FuncSignature(
            action["codeblockName"],
            action["name"],
            []
        )
        print(signature.to_external_signature())
        print(signature.register_generation())
        return

    permuted: Permute[ParamSet] = permute(sets)
    for permutation in permuted:
        flattened: ParamSet = [item for sublist in permutation for item in sublist]
        print(f"")

        signature = FuncSignature(
            action["codeblockName"],
            action["name"],
            flattened
        )

        print(signature.to_external_signature())
        print(signature.register_generation())


if __name__ == "__main__":
    main()