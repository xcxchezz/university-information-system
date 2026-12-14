"""Read class signatures from javap, ignoring synthetic lambda helpers."""
from pathlib import Path
import subprocess, re, sys
root = Path(__file__).resolve().parents[1]
folder = Path(sys.argv[1]) if len(sys.argv)>1 else root / 'out'
names = sorted(f.stem for f in (folder/'uis').glob('*.class') if f.stem not in {'Checks', 'ConsoleChecks'})
assert names, 'Compile first'
data = subprocess.check_output(['java','-m','jdk.jdeps/com.sun.tools.javap.Main','-private','-classpath',str(folder), *['uis.'+n for n in names]],text=True)
lines = ['@startuml','skinparam classAttributeIconSize 0']
edges = []
for block in data.split('Compiled from ')[1:]:
    signature, *members = re.sub(r'(java\.(lang|util|time)|uis)\.', '', block).splitlines()[1:]
    kind, name, base = re.fullmatch(r'public ((?:abstract )?class) (\w+)(?: extends (\w+))? \{', signature).groups()
    lines.append(f'{kind} {name} {{')
    if base: edges.append(f'{base} <|-- {name}')
    for member in members[:-1]:
        if 'lambda$' in member: continue
        m = member.strip().rstrip(';')
        sign = '~'
        for prefix, sym in [('public ', '+'),('private ', '-'),('protected ', '#')]:
            if m.startswith(prefix): sign, m = sym, m[len(prefix):]
        lines.append('  '+sign+' '+m.replace('static ', '{static} '))
        if '(' not in m:
            for target in names:
                if re.search(r'\b'+target+r'\b', m):
                    edges.append(name+' --> '+ ('"*" ' if 'List<' in m else '')+target+' : '+m.split()[-1])
    lines.append('}')
(root/'docs/reverse.puml').write_text('\n'.join(lines+edges+['@enduml','']),encoding='utf8')
