"""Build Java skeletons from the subset of PlantUML used in model.puml."""
from pathlib import Path
import re
root = Path(__file__).resolve().parents[1]
model = (root / 'docs/model.puml').read_text(encoding='utf8')
out = root / 'docs/generated/uis'
out.mkdir(exist_ok=True, parents=True)
parents = {child: parent for parent, child in re.findall(r'(\w+) <\|-- (\w+)', model)}
for kind, name, body in re.findall(r'((?:abstract )?class) (\w+) \{([^}]*)\}', model):
    base = ' extends ' + parents[name] if name in parents else ''
    lines = ['package uis;', '', 'import java.time.LocalDate;', 'import java.util.List;', '',
             f'public {kind} {name}{base} {{']
    for item in body.strip().splitlines():
        signature, typ = item.strip()[2:].split(': ')
        if '(' in signature:
            lines += [f'    public {typ} {signature} {{', '        throw new UnsupportedOperationException();', '    }']
        else:
            lines.append(f"    private {typ} {signature};")
    (out / (name+'.java')).write_text('\n'.join(lines+['}', '']), encoding='utf8')
