from abc import ABC, abstractmethod
from ..model.moviment import Moviment
from ..model.enum_tipus_moviment import TipusMoviment

class Idao_db_moviment(ABC):

    @abstractmethod
    def insercio_moviment(
        self,
        tipus: TipusMoviment,
        observacions: str,
        idConjunt: int,
        idPeca: int
    ) -> bool:
        pass

    @abstractmethod
    def get_moviments(self) -> list[Moviment]:
        pass

    @abstractmethod
    def aconseguir_moviment_anterior(
        self,
        idPeca: int
    ) -> Moviment | None:
        pass
