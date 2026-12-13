from .negoci_general import negoci_general

from mysql.connector.connection import MySQLConnection

from ..model.peca import Peca
from ..model.enum_tipus_moviment import TipusMoviment


class negoci_admin(negoci_general):

    def __init__(self, db_connection: MySQLConnection):
        super().__init__(db_connection)

    def actualitzar_peca(self, actualitzacio_peca: Peca, idpeca: int) -> str:
        try:
            valor_conjunt_moviment = self.dao_db_conjunt_moviment.inserir_conjunt()

            if not self.dao_db_peca.update_inventari(idpeca, actualitzacio_peca):
                raise ValueError(f"No s'ha pogut actualitzar la peça amb ID {idpeca}.")

            text_actualitzacio = (
                f"Peça actualitzada correctament.\n"
                f"Nous valors:\n{actualitzacio_peca}"
            )

            self.dao_db_moviment.insercio_moviment(
                tipus=TipusMoviment.MODIFICACIO,
                observacions=text_actualitzacio,
                idConjunt=valor_conjunt_moviment,
                idPeca=idpeca,
            )

            self.db_connection.commit()

            return text_actualitzacio

        except Exception as e:
            self.db_connection.rollback()
            print("Error en actualitzar la peça")
            raise

    def insercio_peca(self, insercio_peca: Peca) -> str:
        try:
            valor_conjunt_moviment = self.dao_db_conjunt_moviment.inserir_conjunt()

            idPeca_ = self.dao_db_peca.insert_inventari(insercio_peca)

            insercio_peca.idPeca = idPeca_

            text_insercio = (
                f"Peça inserida correctament.\n"
                f"Valors:\n{insercio_peca}"
            )

            self.dao_db_moviment.insercio_moviment(
                tipus=TipusMoviment.CREACIO,
                observacions=text_insercio,
                idConjunt=valor_conjunt_moviment,
                idPeca=idPeca_
            )

            self.db_connection.commit()

            return text_insercio

        except Exception:
            self.db_connection.rollback()
            print("Error en inserir la peça")
            raise

    def eliminar_peca_del_sistema(self, idpeca: int) -> str:
        try:
            valor_conjunt_moviment = self.dao_db_conjunt_moviment.inserir_conjunt()

            if not self.dao_db_peca.delete_inventari(idpeca):
                raise ValueError(f"No existeix cap peça activa amb ID {idpeca}.")

            text_eliminacio = f"Peça amb ID {idpeca} donada de baixa."

            self.dao_db_moviment.insercio_moviment(
                tipus=TipusMoviment.ELIMINAR,
                observacions=text_eliminacio,
                idConjunt=valor_conjunt_moviment,
                idPeca=idpeca
            )

            self.db_connection.commit()

            return text_eliminacio

        except Exception:
            self.db_connection.rollback()
            print("Error en eliminar la peça")
            raise
