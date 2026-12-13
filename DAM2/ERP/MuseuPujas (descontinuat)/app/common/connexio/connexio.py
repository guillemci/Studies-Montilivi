import mysql.connector

class Connexio:

    DB_HOST = "127.0.0.1"
    DB_PORT = 3306
    DB_USER = "root"
    DB_PASSWORD = "toor"
    DB_NAME = "db_biblio"

    _connexio = None

    @staticmethod
    def obtenir_connexio():
        try:
            if Connexio._connexio is None:
                Connexio._connexio = mysql.connector.connect(
                    host=Connexio.DB_HOST,
                    port=Connexio.DB_PORT,
                    user=Connexio.DB_USER,
                    password=Connexio.DB_PASSWORD,
                    database=Connexio.DB_NAME
                )

            return Connexio._connexio

        except mysql.connector.Error as error:
            print(f"Error en connectar amb la base de dades: {error}")
            raise error
