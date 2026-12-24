import abc
import json
from abc import abstractmethod
from dataclasses import dataclass
from typing import Sequence

ACTION_DUMP_FILE_NAME: str = "./generator/resources/codeslots_actiondump_9_1.json"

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
    "VARIABLE": "Any?",
    "ANY_TYPE": "Any?",
    "PARTICLE": "ParticleEffect",
    "ITEM": "Item",
    "LIST": "DfList<*>",
    "DICT": "DfDict<*, *>",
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
    def parse_slot_set(action: dict, raw_slots: list[dict]) -> SlotSet:
        real_slots = []
        for slot in raw_slots:
            if slot["type"] == "static":
                continue

            try:
                real_slot = Slot.from_dict(action, slot)
                real_slots.append(real_slot)
            except KeyError as k:
                pass
        return real_slots

    @staticmethod
    def from_dict(action: dict, value: dict) -> Slot:
        match value["type"]:
            case "tag":
                default_option = ""
                chest_slot = None
                tag_set = reversed(list(action["tags"]))
                for tag in tag_set:
                    if tag["name"] == value["tag"]:
                        chest_slot = tag["slot"]
                        if "defaultOption" in tag:
                            default_option = tag["defaultOption"]
                        else:
                            default_option = tag["options"][0]["name"]
                return Tag(value["id"], value["tag"], default_option, chest_slot)
            case "single":
                return Singleton(value["id"], value["argument"]["type"], value["optional"])
            case "plural":
                return Plural(value["id"], value["argument"]["type"], value["minimumLength"])
            case "or":
                variant_set = []
                variants = value["variants"]
                for variant in variants:
                    raw_slots = variant["slots"]
                    slot_set = Slot.parse_slot_set(action, raw_slots)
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
    optional: bool

    def __init__(self, id: int, argtype: str, optional: bool = False):
        self.id = id
        self.argtype = argtype
        self.optional = optional

    def permutation_options(self) -> Permute[FuncParam]:
        return [
            [
                FuncParam(
                    self.id,
                    f"single{self.id}_{self.argtype}",
                    self.argtype,
                    f"s{self.argtype[0].lower()}",
                    self.optional,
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
                    False,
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
    default: str
    chest_slot: int

    def __init__(self, id: int, name: str, default: str, chest_slot: int):
        self.id = id
        self.name = name
        self.default = default
        self.chest_slot = chest_slot

    def permutation_options(self) -> Permute[FuncParam]:
        return [
            [
                FuncParam(
                    self.id,
                    f"tag{self.id}",
                    "TEXT",
                    f"t",
                    False,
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
            return f"external fun {func_name}({signature})"

    def register_generation(self) -> str:
        intrinsic_name = f"diamondfire.intrinsics.codeblocks.{self.func_name()}"

        out_str = ""
        out_str += f'\n    register("{intrinsic_name}") {{'

        out_str += f'\n        {code_block_map[self.codeblock]}("{self.action_name}", args {{'
        pidx = 0
        param_iter = ListIter(self.params)
        try:
            while True:
                param = param_iter.next()
                if isinstance(param.slot, Singleton):
                    out_str += '\n            '
                    out_str += f'singleton("{param.slot.id}", params[{pidx}])'

                if isinstance(param.slot, Plural):
                    out_str += '\n            '
                    out_str += f'plural("{param.slot.id}", listOf(params[{pidx}]'
                    pidx += 1
                    while True:
                        peeking = param_iter.peek()
                        if peeking is not None and peeking.slot is param.slot:
                            _ = param_iter.next()
                            out_str += f', params[{pidx}]'
                            pidx += 1
                        else:
                            out_str += '))'
                            break
                    # pidx already points at the next param
                    continue

                if isinstance(param.slot, Tag):
                    out_str += '\n            '
                    out_str += f'singleton("{param.slot.id}", blockTag("{param.slot.name}", "{param.slot.default}", params[{pidx}], {param.slot.chest_slot}))'
                pidx += 1
        except StopIteration:
            pass

        out_str += '\n        })'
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
    # whether this param should be marked optional with = null
    mark_optional: bool
    # handled by func sig
    return_in: bool

    def __init__(self, id: int, name: str, ty: str, symbol: str, mark_optional: bool, slot: Slot):
        self.id = id
        self.name = name
        self.type = ty
        self.symbol = symbol
        self.slot = slot
        self.mark_optional = mark_optional
        self.return_in = False




def in_chest_order(action: dict) -> list[dict]:
    """
    Slots are listed by id, which isn't always the order the chest needs them in. Their `index` isn't
    always right either, so it is only used if it agrees with the arguments documented on the action's icon.
    """
    slots: list[dict] = action["slots"]
    tags = [slot for slot in slots if slot["type"] == "tag"]
    values = [slot for slot in slots if slot["type"] != "tag"]
    if any("index" not in slot or "argument" not in slot for slot in values):
        return slots

    documented = [arg.get("type") for arg in action["icon"].get("arguments", [])]
    by_index = sorted(values, key=lambda slot: slot["index"])
    if [slot["argument"].get("type") for slot in by_index] == documented[:len(by_index)]:
        return tags + by_index
    return slots


def main():
    action_dump = get_action_dump()
    actions = action_dump["actions"]
    signatures: list[FuncSignature] = []

    cnt = 0
    for action in actions:
        block = action["codeblockName"]

        if block in ["REPEAT", "CALL FUNCTION", "FUNCTION",
                     "PROCESS", "START PROCESS",
                     "PLAYER EVENT", "ENTITY EVENT", "GAME EVENT"]:
            continue

        if "legacyReplacement" in action:
            continue

        raw_slots: list[dict] = in_chest_order(action)
        real_slots = Slot.parse_slot_set(action, raw_slots)


        permset = []
        for slot in real_slots:
            permset.append(slot.permutation_options())

        signatures.extend(get_signatures(action, permset))

        cnt += 1

    print(f"Found {cnt} actions, pasting into files")

    with open("df-api/src/main/kotlin/diamondfire/intrinsics/codeblocks/GeneratedIntrinsicSignatures.kt", "w+") as f:
        f.write("package diamondfire.intrinsics.codeblocks")
        f.write("\n\n")
        f.write("""
        import diamondfire.values.*
        """)

        external_sigs = map(FuncSignature.to_external_signature, signatures)
        external_sigs = list(dict.fromkeys(external_sigs))

        for sig in external_sigs:
            f.write(sig)
            f.write("\n")

    with open("kotlin-compiler/src/main/kotlin/dev/akarah/kt2df/compiler/compiler/codegen/intrinsics/generated/GeneratedIntrinsicRegistration.kt", "w+") as f:
        f.write("package dev.akarah.kt2df.compiler.compiler.codegen.intrinsics.generated")
        f.write("\n\n")
        f.write("""
        import dev.akarah.kt2df.compiler.compiler.codegen.intrinsics.IntrinsicRegistry
        import dev.akarah.kt2df.compiler.codetemplate.varitem.args.args
        """)
        f.write("fun IntrinsicRegistry.generatedIntrinsics() {\n")
        for sig in signatures:
            f.write(sig.register_generation())
            f.write("\n")
        f.write("}\n")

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
            .replace("=", "eq")
            .replace(" ", "_")
            .replace(">", "ge")
            .replace("<", "le"))


def collect_kotlin_sig(set: ParamSet) -> str:
    out = []
    for param in set:
        if param.mark_optional:
            if param.type.endswith("?"):
                out.append(f"{param.name}: {type_map[param.type]} = null")
            else:
                out.append(f"{param.name}: {type_map[param.type]}? = null")
        else:
            out.append(f"{param.name}: {type_map[param.type]}")
    return ", ".join(out)

def get_signatures(action: dict, sets: list[Permute[FuncParam]]) -> list[FuncSignature]:
    if len(sets) == 0:
        return [
            FuncSignature(
                action["codeblockName"],
                action["name"],
                []
            )
        ]

    permuted: Permute[ParamSet] = permute(sets)
    out: list[FuncSignature] = []
    for permutation in permuted:
        flattened: ParamSet = [item for sublist in permutation for item in sublist]

        signature = FuncSignature(
            action["codeblockName"],
            action["name"],
            flattened
        )

        out.append(signature)

    return out


if __name__ == "__main__":
    main()