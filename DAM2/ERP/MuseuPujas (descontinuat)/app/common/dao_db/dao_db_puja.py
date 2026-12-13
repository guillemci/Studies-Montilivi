import mysql.connector
 
from ..interficies.Idao_db_puja import Idao_db_puja
from ..model.puja import Puja
from ..model.DTOs.pujaDetall import PujaDetall
from ..model.puja import EstatPuja, Puja
from ..model.peca import Peca
from ..model.participacio import Participacio
from ..model.usuari_museu import UsuariMuseu
from..model.DTOs.pujaDetallAvancada import PujaDetallAvancada
from..model.DTOs.participacioDetall import ParticipacioDetall
 
 
class Dao_db_puja(Idao_db_puja):
 
    def __init__(self, db_connection):
        self.db_connection = db_connection
 
        self.sql_insert_puja = """
            INSERT INTO Puja (
                dataInici,
                dataFi,
                preuSortida,
                estat
            ) VALUES (%s, %s, %s, %s)
        """
 
        self.sql_get_puja_by_id = """
            SELECT *
            FROM Puja
            WHERE idPuja = %s
        """

        self.sql_veure_totas_les_pujas = """
            select * 
            from Puja pu 
            join Peca p on p.idPuja = pu.idPuja
        """

        self.sql_veure_totas_les_pujas_i_jugadors = """
            select * 
            from Puja pu 
            join Peca p on p.idPuja = pu.idPuja 
            join Participacio p2 on p2.idPuja = pu.idPuja 
            join UsuariMuseu um on um.idUsuari = p2.idUsuari 
            where pu.estat = "oberta"
        """

        self.sql_veure_guanyador_puja = """
            select *
            from UsuariMuseu um
            join Participacio p on p.idUsuari = um.idUsuari
            join Puja pu on pu.idPuja = p.idPuja
            where pu.idPuja = %s
            and p.importPujat = (
                select max(p2.importPujat)
                from Participacio p2
                where p2.idPuja = pu.idPuja
            )
        """
        
        self.sql_modificar_estat_puja = """
            UPDATE puja
            SET estat = %s
            WHERE idPuja = %s;
        """

        self.sql_get_all_puja = """
            SELECT *
            FROM puja
        """

    def get_all_puja(self) -> list[Puja]:
        try:
            with self.db_connection.cursor(dictionary=True) as cursor:
                cursor.execute(self.sql_get_all_puja)
                resultat = cursor.fetchall()
 
                return [
                    Puja.row_a_objecte(row)
                    for row in resultat
                ]
 
        except mysql.connector.Error:
            print("Error en obtenir totes les pujes")
            raise

    def update_estat_puja(self, item_id: int, estat_puja: EstatPuja) -> bool:
        try:
            with self.db_connection.cursor() as cursor:
                 cursor.execute(
                    self.sql_modificar_estat_puja,
                    (estat_puja.value, item_id)
                )

            resultat = cursor.rowcount > 0

            self.db_connection.commit()
            return resultat

        except mysql.connector.Error:
            self.db_connection.rollback()
            print(f"Error en actualitzar la puja amb ID {item_id} amb l'estat {estat_puja}")
            raise
            
    def veure_totas_les_pujas_i_jugadors(self) -> list[PujaDetallAvancada]:
        try:
            pujes: list[PujaDetallAvancada] = []

            with self.db_connection.cursor(dictionary=True) as cursor:
                cursor.execute(self.sql_veure_totas_les_pujas_i_jugadors)
                resultat = cursor.fetchall()

                for row in resultat:
                    puja: Puja = Puja.row_a_objecte(row)
                    peca: Peca = Peca.row_a_objecte(row)
                    participacio: Participacio = Participacio.row_a_objecte(row)
                    usuariMuseu: UsuariMuseu = UsuariMuseu.row_a_objecte(row)

                    puja_detall_avancada = next((p for p in pujes if p.puja.idPuja == puja.idPuja),None)

                    if puja_detall_avancada is None:
                        puja_detall_avancada = PujaDetallAvancada(puja, [], [], [])
                        pujes.append(puja_detall_avancada)

                if not any(p.idPeca == peca.idPeca for p in puja_detall_avancada.peces):
                    puja_detall_avancada.peces.append(peca)

                if not any(p.idParticipacio == participacio.idParticipacio for p in puja_detall_avancada.participacions):
                    puja_detall_avancada.participacions.append(participacio)

                if not any(u.idUsuari == usuariMuseu.idUsuari for u in puja_detall_avancada.usuaris_museu):
                    puja_detall_avancada.usuaris_museu.append(usuariMuseu)

            return pujes

        except mysql.connector.Error:
            print("Error en obtenir la vista de puja")
            raise

    def veure_totas_les_pujas(self) -> list[PujaDetall]:
        try:
            pujes: list[PujaDetall] = []

            with self.db_connection.cursor(dictionary=True) as cursor:
                cursor.execute(self.sql_veure_totas_les_pujas)
                resultat = cursor.fetchall()

                for row in resultat:
                    puja: Puja = Puja.row_a_objecte(row)
                    peca: Peca = Peca.row_a_objecte(row)

                    puja_detall = next((p for p in pujes if p.puja.idPuja == puja.idPuja),None)

                    if puja_detall is None:
                        puja_detall = PujaDetall(puja, [])
                        pujes.append(puja_detall)

                    puja_detall.peces.append(peca)

            return pujes

        except mysql.connector.Error:
            print("Error en obtenir la vista de puja")
            raise



    
    def insert_puja(self, puja: Puja) -> int:
        try:
            with self.db_connection.cursor() as cursor:
                cursor.execute(
                    self.sql_insert_puja,
                    (
                        puja.dataInici,
                        puja.dataFi,
                        puja.preuSortida,
                        puja.estat.value
                    )
                )
 
                idPuja = cursor.lastrowid
 
            self.db_connection.commit()
 
            return idPuja
 
        except mysql.connector.Error:
            self.db_connection.rollback()
            print("Error en inserir la puja")
            raise
 
    def get_puja_by_id(self, item_id: int) -> Puja | None:
        try:
            with self.db_connection.cursor(dictionary=True) as cursor:
                cursor.execute(
                    self.sql_get_puja_by_id,
                    (item_id,)
                )
 
                resultat = cursor.fetchone()
 
                if resultat is not None:
                    return Puja.row_a_objecte(resultat)
 
                return None
 
        except mysql.connector.Error:
            print(f"Error en obtenir la puja amb ID {item_id}")
            raise

    def veure_guanyador_puja(self, idPuja: int) -> ParticipacioDetall | None:
        try:
            with self.db_connection.cursor(dictionary=True) as cursor:
                cursor.execute(self.sql_veure_guanyador_puja,(idPuja,))

                row = cursor.fetchone()

                if row is None:
                    return None

                usuari: UsuariMuseu = UsuariMuseu.row_a_objecte(row)
                participacio: Participacio = Participacio.row_a_objecte(row)
                puja: Puja = Puja.row_a_objecte(row)

                return ParticipacioDetall(usuari, participacio, puja)

        except mysql.connector.Error:
            print("Error en obtenir el guanyador de la puja")
            raise