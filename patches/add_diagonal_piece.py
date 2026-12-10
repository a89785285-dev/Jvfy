from pathlib import Path
import re

root = Path("BlockMaster")
game = root / "app/src/main/java/com/example/blockmaster/GameView.kt"
text = game.read_text()

# Add the exact diagonal two-cell footprint at the beginning of the existing shape pool.
marker = "private val shapes = listOf("
assert marker in text, "Could not find the existing shape pool."
start = text.index(marker) + len(marker)
if 'listOf("10", "01")' not in text:
    text = text[:start] + '\n        listOf("10", "01"),' + text[start:]

# Reserve palette index 5 for this piece, making it blue in every theme.
for fn, color in [
    ("cubeL", "0xFF2588E8.toInt()"),
    ("cubeD", "0xFF1457B8.toInt()"),
]:
    pattern = rf"(private fun {fn}\(i: Int\) = )(.*)"
    text, count = re.subn(pattern, rf"\g<1>if (i == 5) {color} else (\2)", text, count=1)
    assert count == 1, f"Could not patch {fn} color function."
    # Keep Kotlin's original expression grouped as the else branch.
    line_start = text.index(f"private fun {fn}(i: Int) =")
    line_end = text.find("\n", line_start)
    line = text[line_start:line_end]
    prefix = f"private fun {fn}(i: Int) = if (i == 5) {color} else "
    rhs = line[len(prefix):]
    if rhs.startswith("(") and rhs.endswith(")"):
        rhs = rhs[1:-1]
    text = text[:line_start] + prefix + rhs + text[line_end:]

# Extend only the cube paint arrays and their initialization loop for the reserved blue.
text, count = re.subn(r"(private val cube(?:Base|Face) = arrayOfNulls<Paint>\()5(\))", r"\g<1>6\2", text)
assert count == 2, f"Expected two paint arrays, found {count}."
paint_start = text.index("private fun cubePaints()")
paint_end = text.find("\n    }", paint_start)
paint_block = text[paint_start:paint_end]
paint_block, count = re.subn(r"for \(i in 0\.\.4\)", "for (i in 0..5)", paint_block, count=1)
assert count == 1, "Could not extend the cube paint initialization loop."
text = text[:paint_start] + paint_block + text[paint_end:]

# The new shape receives palette index 5; all existing pieces keep their random colors.
tray_start = text.index("private fun newTray()")
tray_end = text.find("\n    }", tray_start)
tray_block = text[tray_start:tray_end]
old_piece = "Piece(pool.random(), (0..4).random())"
assert old_piece in tray_block, "Could not find the existing random piece constructor."
tray_block = tray_block.replace(
    old_piece,
    'run { val shape = pool.random(); Piece(shape, if (shape == listOf("10", "01")) 5 else (0..4).random()) }',
    1,
)
text = text[:tray_start] + tray_block + text[tray_end:]
game.write_text(text)

gradle = root / "app/build.gradle.kts"
gradle_text = gradle.read_text()
lines = gradle_text.splitlines()
code_index = next((i for i, line in enumerate(lines) if "versionCode" in line and "=" in line), None)
name_index = next((i for i, line in enumerate(lines) if "versionName" in line and "=" in line), None)
assert code_index is not None and name_index is not None, "Could not read app version."
code_rhs = lines[code_index].split("=", 1)[1]
current_code = int("".join(ch for ch in code_rhs if ch.isdigit()))
next_code = current_code + 1
indent = lines[code_index][:len(lines[code_index]) - len(lines[code_index].lstrip())]
lines[code_index] = f"{indent}versionCode = {next_code}"
name_indent = lines[name_index][:len(lines[name_index]) - len(lines[name_index].lstrip())]
next_name = f"1.{next_code - 1}"
lines[name_index] = f'{name_indent}versionName = "{next_name}"'
gradle.write_text("\n".join(lines) + "\n")

print("Added the two-cell diagonal blue piece; bumped app version to 1.1 (versionCode 2).")
