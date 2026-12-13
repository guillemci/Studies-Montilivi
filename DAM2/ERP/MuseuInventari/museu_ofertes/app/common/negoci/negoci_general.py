from ..dao_db.dao_db_autor import Dao_db_autor
from ..dao_db.dao_db_conjunt_moviment import Dao_db_conjunt_moviment
from ..dao_db.dao_db_moviment import Dao_db_moviment
from ..dao_db.dao_db_peca import Dao_db_inventari
from ..dao_db.dao_db_proveidor import Dao_db_proveidor
from ..dao_db.dao_db_usuari_museu import Dao_db_usuari_museu
import mysql.connector
from mysql.connector.connection import MySQLConnection
from ..model.peca import Peca
from ..model.usuari_museu import UsuariMuseu
from ..model.enum_tipus_moviment import TipusMoviment
from ..model.DTOs.pecaDetall import PecaDetall


class negoci_general:

    def __init__(self, db_connection: MySQLConnection):
        self.db_connection = db_connection

        self.dao_db_autor = Dao_db_autor(db_connection)
        self.dao_db_conjunt_moviment = Dao_db_conjunt_moviment(db_connection)
        self.dao_db_moviment = Dao_db_moviment(db_connection)
        self.dao_db_peca = Dao_db_inventari(db_connection)
        self.dao_db_proveidor = Dao_db_proveidor(db_connection)
        self.dao_db_usuari_museu = Dao_db_usuari_museu(db_connection)

    def aconseguir_peces_en_pertenencia(self, usuari: UsuariMuseu) -> list[Peca]:
        try:
            peces_en_pertenencia = self.dao_db_peca.get_peces_usuari(usuari)

            if peces_en_pertenencia:
                valor_conjunt_moviment = self.dao_db_conjunt_moviment.inserir_conjunt()

                for peca in peces_en_pertenencia:
                    self.dao_db_moviment.insercio_moviment(
                        observacions="Consulta de peces en pertinença",
                        idPeca=peca.idPeca,
                        idConjunt=valor_conjunt_moviment,
                        tipus=TipusMoviment.VISTA
                    )

                self.db_connection.commit()

            return peces_en_pertenencia

        except mysql.connector.Error:
            self.db_connection.rollback()
            print("Error en obtenir les peces en pertinença")
            raise

    def aconseguir_vista_peces(self) -> list[PecaDetall]:
        try:
            vista_peces = self.dao_db_peca.veure_totes_les_peces_detall()

            if vista_peces:
                valor_conjunt_moviment = self.dao_db_conjunt_moviment.inserir_conjunt()

                for peca_detall in vista_peces:
                    self.dao_db_moviment.insercio_moviment(
                        observacions="Consulta de la vista de peces",
                        idPeca=peca_detall.peca.idPeca,
                        idConjunt=valor_conjunt_moviment,
                        tipus=TipusMoviment.VISTA
                    )

                self.db_connection.commit()

            return vista_peces

        except mysql.connector.Error:
            self.db_connection.rollback()
            print("Error en obtenir la vista de peces")
            raise

    def mirar_peca_per_id(self, idPeca: int) -> Peca | None:
        return self.dao_db_peca.get_inventari_by_id(idPeca)
