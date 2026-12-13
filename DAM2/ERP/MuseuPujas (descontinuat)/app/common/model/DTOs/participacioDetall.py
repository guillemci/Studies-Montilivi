from dataclasses import dataclass
from usuari_museu import UsuariMuseu
from participacio import Participacio
from puja import Puja

@dataclass
class ParticipacioDetall:
    usuari: UsuariMuseu
    participacio: Participacio
    puja: Puja