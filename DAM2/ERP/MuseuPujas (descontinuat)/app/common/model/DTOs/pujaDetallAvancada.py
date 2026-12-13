from dataclasses import dataclass, field
from ..puja import Puja
from ..peca import Peca
from ..participacio import Participacio
from ..usuari_museu import UsuariMuseu

@dataclass
class PujaDetallAvancada:
    puja: Puja
    peces: list[Peca]
    participacions: list[Participacio]
    usuaris_museu: list[UsuariMuseu]

    