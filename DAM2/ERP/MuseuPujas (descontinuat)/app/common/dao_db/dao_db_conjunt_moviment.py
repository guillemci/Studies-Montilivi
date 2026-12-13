import mysql.connector


class Dao_db_conjunt_moviment:

    def __init__(self, db_connection):
        self.db_connection = db_connection

        self.sql_ultima_id_conjunt = """
            SELECT MAX(idConjunt) AS ultima_id
            FROM ConjuntMoviment
        """

        self.sql_insert_conjunt = """
            INSERT INTO ConjuntMoviment(idConjunt)
            VALUES (%s)
        """

    def aconseguir_seguent_id(self) -> int:
        try:
            with self.db_connection.cursor(dictionary=True) as cursor:
                cursor.execute(self.sql_ultima_id_conjunt)
                resultat = cursor.fetchone()

                return (resultat["ultima_id"] or 0) + 1

        except mysql.connector.Error:
            print("Error en obtenir el següent ID del conjunt")
            raise

    def inserir_conjunt_id(self, idConjunt: int) -> None:
        try:
            with self.db_connection.cursor() as cursor:
                cursor.execute(
                    self.sql_insert_conjunt,
                    (idConjunt,)
                )

            self.db_connection.commit()

        except mysql.connector.Error:
            self.db_connection.rollback()
            print("Error en inserir el conjunt de moviment")
            raise