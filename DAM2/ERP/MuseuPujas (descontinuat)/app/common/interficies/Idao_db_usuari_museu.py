from abc import ABC, abstractmethod
from ..model.usuari_museu import UsuariMuseu
 
 
class Idao_db_usuari_museu(ABC):
 
    @abstractmethod
    def insert_usuari_museu(self, usuari: UsuariMuseu) -> int:
        pass

    @abstractmethod
    def get_usuari_museu_by_nom_password(
        self, nom: str, password: str
    ) -> UsuariMuseu | None:
        pass