import mysql.connector

from datetime import date

from ..interficies.Idao_db_moviment import Idao_db_moviment
from ..model.moviment import Moviment
from ..model.enum_tipus_moviment import TipusMoviment


class Dao_db_moviment(Idao_db_moviment):

    def __init__(self, db_connection):
        self.db_connection = db_connection

        self.sql_insert_moviment = """
            INSERT INTO moviment (
                data,
                tipus,
                observacions,
                idPeca,
                idConjunt,
                idUsuari
            ) VALUES (%s, %s, %s, %s, %s, %s)
        """

        self.sql_aconseguir_moviment_anterior = """
            SELECT *
            FROM moviment
            WHERE idPeca = %s
            AND idMoviment = (
                SELECT MAX(idMoviment)
                FROM moviment
                WHERE idPeca = %s
            )
        """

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
        idPeca: int,
        idUsuari: int | None = None
    ) -> bool:

        try:
            if idUsuari is None:
                moviment_anterior = self.aconseguir_moviment_anterior(idPeca)

                if moviment_anterior is not None:
                    idUsuari = moviment_anterior.idUsuari

            with self.db_connection.cursor() as cursor:

                cursor.execute(
                    self.sql_insert_moviment,
                    (
                        date.today(),
                        tipus.value,
                        observacions,
                        idPeca,
                        idConjunt,
                        idUsuari
                    )
                )

                inserit = cursor.rowcount > 0

            self.db_connection.commit()

            return inserit

        except mysql.connector.Error as e:
            self.db_connection.rollback()
            print("Error en inserir el moviment")
            raise