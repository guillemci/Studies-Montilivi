import mysql.connector

from datetime import datetime

from ..interficies.Idao_db_moviment import Idao_db_moviment
from ..model.moviment import Moviment
from ..model.enum_tipus_moviment import TipusMoviment


class Dao_db_moviment(Idao_db_moviment):

    def __init__(self, db_connection):
        self.db_connection = db_connection

        self.sql_insert_moviment = """
            INSERT INTO Moviment (
                data,
                tipus,
                observacions,
                idPeca,
                idConjunt
            ) VALUES (%s, %s, %s, %s, %s)
        """

        self.sql_get_moviments = """
            SELECT *
            FROM Moviment
            ORDER BY data DESC, idMoviment DESC
        """

        self.sql_aconseguir_moviment_anterior = """
            SELECT *
            FROM Moviment
            WHERE idPeca = %s
            AND idMoviment = (
                SELECT MAX(idMoviment)
                FROM Moviment
                WHERE idPeca = %s
            )
        """

    def get_moviments(self) -> list[Moviment]:
        try:
            with self.db_connection.cursor(dictionary=True) as cursor:
                cursor.execute(self.sql_get_moviments)
                resultat = cursor.fetchall()

                return [
                    Moviment.row_a_objecte(row)
                    for row in resultat
                ]

        except mysql.connector.Error:
            print("Error en obtenir els moviments")
            raise

    def aconseguir_moviment_anterior(
        self,
        idPeca: int
    ) -> Moviment | None:

        try:
            with self.db_connection.cursor(dictionary=True) as cursor:

                cursor.execute(
                    self.sql_aconseguir_moviment_anterior,
                    (idPeca, idPeca)
                )

                resultat = cursor.fetchone()

                if resultat is not None:
                    resultat = Moviment.row_a_objecte(resultat)

                return resultat

        except mysql.connector.Error as e:
            print("Error en obtenir l'últim moviment")
            raise

    def insercio_moviment(
        self,
        tipus: TipusMoviment,
        observacions: str,
        idConjunt: int,
        idPeca: int
    ) -> bool:

        try:
            with self.db_connection.cursor() as cursor:

                cursor.execute(
                    self.sql_insert_moviment,
                    (
                        datetime.now(),
                        tipus.value,
                        observacions,
                        idPeca,
                        idConjunt
                    )
                )

                inserit = cursor.rowcount > 0

            return inserit

        except mysql.connector.Error as e:
            print("Error en inserir el moviment")
            raise
