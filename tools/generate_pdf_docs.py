#!/usr/bin/env python3
"""Generate a simple PDF from docs/PROJECT_DOCUMENTATION.md without external deps."""

from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
SOURCE_MD = ROOT / "docs" / "PROJECT_DOCUMENTATION.md"
OUTPUT_PDF = ROOT / "docs" / "Uno-Game-Engine-Documentation.pdf"

LEFT_MARGIN = 50
TOP_MARGIN = 740
BOTTOM_MARGIN = 60
LINE_HEIGHT = 14
MAX_CHARS = 90


def escape_pdf_text(value: str) -> str:
    return value.replace("\\", "\\\\").replace("(", "\\(").replace(")", "\\)")


def wrap_line(line: str, width: int = MAX_CHARS) -> list[str]:
    words = line.split()
    if not words:
        return [""]

    lines: list[str] = []
    current = words[0]
    for word in words[1:]:
        candidate = f"{current} {word}"
        if len(candidate) <= width:
            current = candidate
        else:
            lines.append(current)
            current = word
    lines.append(current)
    return lines


def markdown_to_plain_lines(markdown_text: str) -> list[str]:
    plain_lines: list[str] = []
    in_code_block = False

    for raw in markdown_text.splitlines():
        line = raw.rstrip()

        if line.startswith("```"):
            in_code_block = not in_code_block
            continue

        if in_code_block:
            plain_lines.extend(wrap_line(f"    {line}"))
            continue

        if not line:
            plain_lines.append("")
            continue

        if line.startswith("# "):
            plain_lines.append(line[2:].upper())
            plain_lines.append("")
            continue

        if line.startswith("## ") or line.startswith("### "):
            plain_lines.append(line.split(" ", 1)[1])
            plain_lines.append("")
            continue

        if line.startswith("- "):
            plain_lines.extend(wrap_line(f"• {line[2:]}"))
            continue

        plain_lines.extend(wrap_line(line))

    return plain_lines


def build_pages(lines: list[str]) -> list[list[str]]:
    pages: list[list[str]] = [[]]
    y = TOP_MARGIN

    for line in lines:
        if y < BOTTOM_MARGIN:
            pages.append([])
            y = TOP_MARGIN

        pages[-1].append(line)
        y -= LINE_HEIGHT

    return pages


def build_content_stream(page_lines: list[str]) -> bytes:
    commands = ["BT", "/F1 11 Tf"]
    y = TOP_MARGIN

    for line in page_lines:
        text = escape_pdf_text(line)
        commands.append(f"1 0 0 1 {LEFT_MARGIN} {y} Tm ({text}) Tj")
        y -= LINE_HEIGHT

    commands.append("ET")
    return "\n".join(commands).encode("latin-1", "replace")


def generate_pdf(lines: list[str], output_path: Path) -> None:
    pages = build_pages(lines)

    objects: list[bytes] = []

    def add_object(data: str | bytes) -> int:
        blob = data.encode("latin-1") if isinstance(data, str) else data
        objects.append(blob)
        return len(objects)

    font_obj = add_object("<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica >>")

    page_object_ids: list[int] = []

    for page_lines in pages:
        stream = build_content_stream(page_lines)
        content = b"<< /Length " + str(len(stream)).encode("ascii") + b" >>\nstream\n" + stream + b"\nendstream"
        content_id = add_object(content)

        page_obj = (
            "<< /Type /Page /Parent {parent} 0 R /MediaBox [0 0 612 792] "
            f"/Resources << /Font << /F1 {font_obj} 0 R >> >> /Contents {content_id} 0 R >>"
        )
        page_id = add_object(page_obj)
        page_object_ids.append(page_id)

    kids = " ".join(f"{pid} 0 R" for pid in page_object_ids)
    pages_obj = add_object(f"<< /Type /Pages /Kids [{kids}] /Count {len(page_object_ids)} >>")

    for pid in page_object_ids:
        page_data = objects[pid - 1].decode("latin-1").replace("{parent}", str(pages_obj))
        objects[pid - 1] = page_data.encode("latin-1")

    catalog_obj = add_object(f"<< /Type /Catalog /Pages {pages_obj} 0 R >>")

    pdf = bytearray()
    pdf.extend(b"%PDF-1.4\n")
    offsets = [0]

    for i, obj in enumerate(objects, start=1):
        offsets.append(len(pdf))
        pdf.extend(f"{i} 0 obj\n".encode("latin-1"))
        pdf.extend(obj)
        pdf.extend(b"\nendobj\n")

    xref_start = len(pdf)
    pdf.extend(f"xref\n0 {len(objects) + 1}\n".encode("latin-1"))
    pdf.extend(b"0000000000 65535 f \n")
    for offset in offsets[1:]:
        pdf.extend(f"{offset:010d} 00000 n \n".encode("latin-1"))

    pdf.extend(
        (
            f"trailer\n<< /Size {len(objects) + 1} /Root {catalog_obj} 0 R >>\n"
            f"startxref\n{xref_start}\n%%EOF\n"
        ).encode("latin-1")
    )

    output_path.parent.mkdir(parents=True, exist_ok=True)
    output_path.write_bytes(pdf)


def main() -> None:
    markdown_text = SOURCE_MD.read_text(encoding="utf-8")
    lines = markdown_to_plain_lines(markdown_text)
    generate_pdf(lines, OUTPUT_PDF)
    print(f"Generated: {OUTPUT_PDF}")


if __name__ == "__main__":
    main()
