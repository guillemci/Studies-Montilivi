from dataclasses import dataclass
from ..peca import Peca
from ..proveidor import Proveidor
from ..autor import Autor

@dataclass
class PecaDetall:
    peca: Peca
    proveidor: Proveidor
    autor: Autor | None
