import json

ACTION_DUMP_FILE_NAME: str = "resources/codeslots_actiondump_9_1.json"

def get_action_dump() -> dict:
    with open(ACTION_DUMP_FILE_NAME) as f:
        return json.loads(f.read())

print(get_action_dump())