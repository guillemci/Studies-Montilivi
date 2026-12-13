from abc import ABC, abstractmethod
from ..model.peca import Peca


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