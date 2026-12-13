from dataclasses import dataclass, field
from ..puja import Puja
from ..peca import Peca

@dataclass
class PujaDetall:
    puja: Puja
    peces: list[Peca]

    