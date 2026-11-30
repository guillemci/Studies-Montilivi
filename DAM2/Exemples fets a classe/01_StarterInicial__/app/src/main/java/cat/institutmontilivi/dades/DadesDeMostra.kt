package cat.institutmontilivi.dades

import cat.institutmontilivi.guerrers.model.Clan
import cat.institutmontilivi.guerrers.model.Guerrer
import cat.institutmontilivi.guerrers.model.Territori

/**
 * Dades fixes per a les @Preview: un territori, un dels seus clans i tres membres del clan.
 *
 * Són dades reals de dades.json (Blaviken i l'Orde del Llop Gris), amb dos canvis:
 * l'historial de batalles de cada guerrer s'ha escurçat a les tres últimes, i el territori
 * té tres fotos de galeria (una de vertical i una en blanc i negre) per provar els carrusels.
 *
 * Els ids d'altres clans i guerrers (aliats, enemics, membres...) són els reals,
 * però aquí no hi ha els objectes corresponents.
 */
object DadesDeMostra {

    val territori = Territori(
        id = "T08",
        nom = "Blaviken",
        ubicacioGeografica = "A prop de Doors of Durin",
        grandariaKm2 = 77519.89,
        tipus = Territori.TipusTerritori.MUNTANYA,
        recursosNaturals = listOf("Or", "Ferro", "Coure", "Seda"),
        idsClans = listOf("C008", "C011", "C018", "C020", "C028", "C038", "C042"),
        clima = Territori.Clima.CONTINENTAL,
        temperaturaMinima = -19.2,
        temperaturaMaxima = 18.8,
        poblacio = 1102462,
        historia = "Fa cent anys una plaga gairebé el va deixar buit.",
        foto = "https://picsum.photos/seed/territori-T08/400/250",
        galeria = listOf(
            "https://picsum.photos/seed/territori-T08-1/400/250",
            "https://picsum.photos/seed/territori-T08-2/250/400",
            "https://picsum.photos/seed/territori-T08-3/400/250?grayscale",
        ),
        mapa = "https://placehold.co/400x300/8D6E63/FFFFFF/png?text=Mapa+de+Blaviken",
    )

    val clan = Clan(
        id = "C008",
        nom = "Orde del Llop Gris",
        origen = "Font Gelada",
        idTerritori = "T08",
        lema = "For he gave it up in the end of his own accord: an important point. No,",
        escut = "https://api.dicebear.com/10.x/shapes/png?seed=escut-C008&size=200",
        anyDeFundacio = 807,
        historia = "Els seus savis repeteixen sovint: «Home is behind, the world ahead»",
        filosofia = Clan.Filosofia.LLIBERTAT,
        idLider = "G0467",
        idsMembres = listOf(
            "G0008", "G0125", "G0231", "G0233", "G0324", "G0338", "G0433", "G0436",
            "G0450", "G0467", "G0511", "G0625", "G0632", "G0755", "G0805", "G0815",
            "G0826", "G0864", "G0914", "G0948", "G0951", "G0961", "G0981",
        ),
        idsEnemics = emptyList(),
        idsAliats = listOf("C029", "C034"),
        recursosEconomics = 656115,
        tecnologiesAvancades = false,
        tradicions = listOf(Clan.Tradicio.RELIGIOSA, Clan.Tradicio.SOCIAL),
        idiomaPrincipal = "Signes dels Boscos",
        religioPredominant = "Cap religió oficial",
        festivitatsImportants = listOf("Ritual de la llum"),
        relacionsInternacionals = emptyList(),
        reputacioGlobal = 88,
        influenciaPolitica = 41,
        capacitatMilitar = 64,
        nivellTecnologic = 85,
        estabilitatEconomica = 15,
        desenvolupamentCultural = 79,
        benestarGeneral = 2,
        habilitatDiplomatica = 43,
        prestigi = 3.5,
    )

    /** El líder del clan: té àlies i foto. */
    val lider = Guerrer(
        id = "G0467",
        nom = "Fèlix Calafell",
        alias = "Mà de Falcó",
        idClan = "C008",
        foto = "https://api.dicebear.com/10.x/adventurer/png?seed=G0467&size=256&backgroundColor=2A34E1",
        color = "#2A34E1",
        motivacio = "Fer-se ric abans dels quaranta",
        historia = "Fèlix Calafell va néixer a King's Landing. Té una cicatriu d'una lluita a Old Forest Road que no ensenya a ningú. Va créixer escoltant històries sobre Penelope.",
        enMissio = false,
        forsa = 92,
        resistencia = 30,
        atac = 9,
        defensa = 96,
        vida = 43,
        agilitat = 46,
        experiencia = 451,
        dataIncorporacio = "1250-05-23",
        reputacio = 96,
        habilitatsEspecials = listOf(Guerrer.Habilitat.ESTRATEGIA, Guerrer.Habilitat.EXPLORACIO, Guerrer.Habilitat.SIGIL),
        equipament = listOf(Guerrer.Equipament.ESPASA),
        rangMilitar = Guerrer.Rang.NOVELL,
        debilitats = listOf("Por a la foscor", "Mala memòria"),
        historialBatalles = listOf(
            Guerrer.Batalla(
                nom = "Enfrontament de Chroyane",
                data = "1250-06-15",
                resultat = Guerrer.Batalla.Resultat.RETIRADA,
                idClanEnemic = null,
            ),
            Guerrer.Batalla(
                nom = "Batalla de Tyrosh",
                data = "1250-06-16",
                resultat = Guerrer.Batalla.Resultat.RETIRADA,
                idClanEnemic = null,
            ),
            Guerrer.Batalla(
                nom = "Assalt d'Eä",
                data = "1250-06-19",
                resultat = Guerrer.Batalla.Resultat.DERROTA,
                idClanEnemic = null,
            ),
        ),
    )

    /** Una llegenda sense àlies. */
    val llegenda = Guerrer(
        id = "G0338",
        nom = "Ardoina Canudas",
        alias = null,
        idClan = "C008",
        foto = "https://api.dicebear.com/10.x/adventurer/png?seed=G0338&size=256&backgroundColor=2EB20E",
        color = "#2EB20E",
        motivacio = "Venjar-se d'un Ice Elemental que li va prendre un ull",
        historia = "Ardoina Canudas va néixer a Daggerfall. Les seves gestes es canten a les tavernes de Torre del Corb. Va ser escuder de Rolland Darklyn. Quan beu massa, sempre acaba dient: «Oh year... the Elder Blood can be fiery»",
        enMissio = true,
        forsa = 27,
        resistencia = 18,
        atac = 81,
        defensa = 17,
        vida = 21,
        agilitat = 60,
        experiencia = 8708,
        dataIncorporacio = "1242-02-24",
        reputacio = 2,
        habilitatsEspecials = listOf(Guerrer.Habilitat.COMBAT, Guerrer.Habilitat.VIGILANCIA, Guerrer.Habilitat.EXPLORACIO),
        equipament = listOf(Guerrer.Equipament.ESCUT, Guerrer.Equipament.CASC, Guerrer.Equipament.MARTELL),
        rangMilitar = Guerrer.Rang.LLEGENDA,
        debilitats = listOf("Vulnerable a la plata"),
        historialBatalles = listOf(
            Guerrer.Batalla(
                nom = "Caça de Storm Atronach",
                data = "1248-04-28",
                resultat = Guerrer.Batalla.Resultat.DERROTA,
                idClanEnemic = null,
            ),
            Guerrer.Batalla(
                nom = "Emboscada d'High Pass",
                data = "1249-02-07",
                resultat = Guerrer.Batalla.Resultat.VICTORIA,
                idClanEnemic = null,
            ),
            Guerrer.Batalla(
                nom = "Defensa de Rozrog",
                data = "1250-06-17",
                resultat = Guerrer.Batalla.Resultat.DERROTA,
                idClanEnemic = null,
            ),
        ),
    )

    /** Un guerrer sense foto: en lloc seu hi ha les inicials (nomesInicials és true). */
    val nomesInicials = Guerrer(
        id = "G0805",
        nom = "Ivet Soler",
        alias = null,
        idClan = "C008",
        foto = "https://ui-avatars.com/api/?name=Ivet+Soler&size=256&background=9EFB56&color=212121&bold=true&rounded=true&format=png",
        color = "#9EFB56",
        motivacio = "Que el seu nom surti a les cançons",
        historia = "Ivet Soler va néixer a New Ghis. Va ser escuder d'Uma. Parla poc, però quan parla tothom escolta.",
        enMissio = true,
        forsa = 31,
        resistencia = 73,
        atac = 36,
        defensa = 49,
        vida = 77,
        agilitat = 13,
        experiencia = 5792,
        dataIncorporacio = "1244-12-04",
        reputacio = 16,
        habilitatsEspecials = listOf(Guerrer.Habilitat.MAGIA),
        equipament = listOf(Guerrer.Equipament.DAGA),
        rangMilitar = Guerrer.Rang.CAP,
        debilitats = listOf("Lentitud de reflexos"),
        historialBatalles = listOf(
            Guerrer.Batalla(
                nom = "Caça de Wraith",
                data = "1250-02-09",
                resultat = Guerrer.Batalla.Resultat.RETIRADA,
                idClanEnemic = null,
            ),
            Guerrer.Batalla(
                nom = "Assalt de Mount Gram",
                data = "1250-05-05",
                resultat = Guerrer.Batalla.Resultat.VICTORIA,
                idClanEnemic = null,
            ),
            Guerrer.Batalla(
                nom = "Assalt de Verkarth",
                data = "1250-06-17",
                resultat = Guerrer.Batalla.Resultat.DERROTA,
                idClanEnemic = null,
            ),
        ),
    )

    /** Els tres guerrers de mostra, amb el líder primer. */
    val guerrers = listOf(lider, llegenda, nomesInicials)
}
