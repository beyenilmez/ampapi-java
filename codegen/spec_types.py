# Extracted from p0t4t0sandwich/ampapi validate_types.py; see third-party-licenses/LICENSE.md.
from dataclasses import dataclass

@dataclass
class TypeField:
    Name: str
    TypeName: str
    Description: str
    Optional: bool = None
    Value: int = None

@dataclass
class TypeDef:
    Description: str
    Fields: list[TypeField]
    SpecialNote: str = None
    SpecialType: str = None
    SerializesAs: str = None
