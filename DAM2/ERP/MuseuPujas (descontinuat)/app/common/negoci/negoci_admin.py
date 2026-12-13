import datetime
import copy
from .negoci_general import negoci_general

import mysql.connector
from mysql.connector.connection import MySQLConnection

from ..model.peca import Peca
from ..model.enum_tipus_moviment import TipusMoviment
from ..model.puja import Puja, EstatPuja


class negoci_admin(negoci_general):

    def __init__(self, db_connection: MySQLConnection):
        super().__init__(db_connection)

    def actualitzar_peca(self, actualitzacio_peca: Peca, idpeca: int) -> str:
        try:
            valor_conjunt_moviment = self.dao_db_conjunt_moviment.aconseguir_seguent_id()

            self.dao_db_peca.update_inventari(idpeca, actualitzacio_peca)

            text_actualitzacio = (
                f"Peça actualitzada correctament.\n"
                f"Nous valors:\n{actualitzacio_peca}"
            )

            self.dao_db_moviment.insercio_moviment(
                tipus=TipusMoviment.MODIFICACIO,
                observacions=text_actualitzacio,
                idConjunt=valor_conjunt_moviment,
                idPeca=actualitzacio_peca.idPeca,
            )

            self.db_connection.commit()

            return text_actualitzacio

        except Exception as e:
            self.db_connection.rollback()
            print("Error en actualitzar la peça")
            raise

    def insercio_peca(self, insercio_peca: Peca) -> str:
        try:
            valor_conjunt_moviment = self.dao_db_conjunt_moviment.aconseguir_seguent_id()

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

def comencar_puja(self, puja: Puja, peces: list[Peca]):
    try:
        if not peces:
            raise ValueError("No es pot començar una puja sense peces.")

        valor_conjunt_moviment = self.dao_db_conjunt_moviment.aconseguir_seguent_id()

        data_actual = datetime.now()

        if puja.dataInici == puja.dataFi:
            raise ValueError("La data d'inici i la data de fi no poden ser iguals.")

        if puja.dataFi < puja.dataInici:
            raise ValueError("La data de fi no pot ser anterior a la data d'inici.")

        if puja.dataInici < data_actual:
            raise ValueError("La data d'inici no pot ser anterior a la data actual.")

        for peca in peces:
            if self.dao_db_peca.mirar_si_peca_es_de_algu(peca):
                self.dao_db_moviment.insercio_moviment(
                    tipus=TipusMoviment.ASSIGNACIO,
                    observacions="S'ha intentat subastar una peça que ja pertany a algú.",
                    idConjunt=valor_conjunt_moviment,
                    idPeca=peca.idPeca
                )
                self.db_connection.commit()
                raise ValueError("La peça ja pertany a algú.")

            if peca.idPuja is not None:
                self.dao_db_moviment.insercio_moviment(
                    tipus=TipusMoviment.ASSIGNACIO,
                    observacions="S'ha intentat assignar la peça, tot i que està en una altra puja.",
                    idConjunt=valor_conjunt_moviment,
                    idPeca=peca.idPeca
                )
                self.db_connection.commit()
                raise ValueError("La peça no pot estar en més d'una puja.")

        self.dao_db_puja.insert_puja(puja)

        for peca in peces:
            peca_clonada = copy.copy(peca)
            peca_clonada.idPuja = puja.idPuja

            self.actualitzar_peca(peca_clonada.idPeca, peca_clonada)

            self.dao_db_moviment.insercio_moviment(
                tipus=TipusMoviment.APOSTADA,
                observacions="La peça ha estat apostada.",
                idConjunt=valor_conjunt_moviment,
                idPeca=peca.idPeca
            )

        self.db_connection.commit()

    except Exception as e:
        self.db_connection.rollback()
        print(f"Error en començar la puja: {e}")
        raise

    def eliminar_peca_del_sistema():
        pass