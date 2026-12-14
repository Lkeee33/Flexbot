# simple helper script to use the desired Python executable to run glob.py
# Expects a path to Python to be exported as "$PYTHON_EXEC"

# Run glob.py with the provided Python executable and forward this script's arguments to it 
$PYTHON_EXEC ./scripts/glob.py "${@:1}"

