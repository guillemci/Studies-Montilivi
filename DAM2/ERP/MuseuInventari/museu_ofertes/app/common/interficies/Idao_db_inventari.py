from abc import ABC, abstractmethod
from ..model.peca import Peca
from ..model.usuari_museu import UsuariMuseu
from ..model.DTOs.pecaDetall import PecaDetall


class Idao_db_inventari(ABC):

    @abstractmethod
    def get_all_inventari(self) -> list[Peca]:
        pass

    @abstractmethod
    def get_inventari_by_id(self, item_id: int) -> Peca | None:
        pass

    @abstractmethod
    def update_inventari(self, item_id: int, updated_item: Peca) -> bool:
        pass

    @abstractmethod
    def delete_inventari(self, item_id: int) -> bool:
        pass

    @abstractmethod
    def insert_inventari(self, peca: Peca) -> int:
        pass

    @abstractmethod
    def get_peces_usuari(self, usuari_museu: UsuariMuseu) -> list[Peca]:
        pass

    @abstractmethod
    def mirar_si_peca_es_de_algu(self, peca: Peca) -> bool:
        pass

    @abstractmethod
    def veure_totes_les_peces_detall(self) -> list[PecaDetall]:
        pass
