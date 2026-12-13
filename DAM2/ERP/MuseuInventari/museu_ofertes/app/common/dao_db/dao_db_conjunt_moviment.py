import mysql.connector

from ..interficies.Idao_db_conjunt_moviment import Idao_db_conjunt_moviment


class Dao_db_conjunt_moviment(Idao_db_conjunt_moviment):

    def __init__(self, db_connection):
        self.db_connection = db_connection

        # idConjunt és AUTO_INCREMENT: la BD genera l'identificador
        self.sql_insert_conjunt = """
            INSERT INTO ConjuntMoviment () VALUES ()
        """

    def inserir_conjunt(self) -> int:
        try:
            with self.db_connection.cursor() as cursor:
                cursor.execute(self.sql_insert_conjunt)

                idConjunt = cursor.lastrowid

            return idConjunt

        except mysql.connector.Error:
            print("Error en inserir el conjunt de moviment")
            raise
