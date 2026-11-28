from pathlib import Path
import random

root = Path(__file__).resolve().parent
source_dir = root / "src"

markers = ["Sourced by 648k.exe"]

def marker_for():
    return f"// {random.choice(markers)}"

for file in source_dir.rglob("*.java"):
    if not file.is_file():
        continue

    try:
        text = file.read_text(encoding="utf-8")
    except (UnicodeDecodeError, OSError):
        continue

    if "Sourced by 648k.exe" in text.lower():
        continue

    lines = text.splitlines()
    if not lines:
        continue

    positions = sorted(
        random.sample(range(len(lines)), min(max(1, len(lines) // 80), 5)),
        reverse=True,
    )

    for position in positions:
        lines.insert(position, marker_for())

    output = "\n".join(lines)
    if text.endswith("\n"):
        output += "\n"

    file.write_text(output, encoding="utf-8")

print("648k needs to relearn Python..")