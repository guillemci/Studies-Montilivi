package com.guillemci.datafakerdadescarregades.dades


import cat.institutmontilivi.guerrers.model.Empresa
import cat.institutmontilivi.guerrers.model.Equip
import cat.institutmontilivi.guerrers.model.Joc

/**
 * Dades fixes utilitzades per a les previews de Compose.
 *
 * Conté una empresa, un equip associat i tres jocs
 * relacionats amb aquest equip.
 */
object DadesDeMostra {
    val empreses = listOf(
        Empresa(
            idEmpresa = "EMP001",
            nomEmpresa = "Nebula Studios",
            nomLegal = "Nebula Studios S.L.",
            descripcio = "Estudi independent dedicat al desenvolupament de videojocs.",
            CEO = "Alex Morgan",
            nombreTreballadors = 45,
            tipusEmpresa = Empresa.TipusEmpresa.ESTUDI_INDEPENDENT,
            sectorEconomic = "Videojocs",
            activitats = "Desenvolupament i distribució de videojocs",
            anyCreacio = 2015,
            facturacioAnualEstimada = 2500000f,
            ubicacio = "Girona, Catalunya",
            abastGeografic = listOf("Europa", "Amèrica"),
            webOficial = "https://nebulastudios.example",
            logoEmpresa = "https://api.dicebear.com/9.x/initials/png?seed=NebulaStudios",
            xarxesSocials = listOf("Instagram", "LinkedIn"),
            estatEmpresa = Empresa.EstatEmpresa.ACTIVA,
            idsCompetencia = emptyList(),
            idsEquip = mutableListOf("EQ001")
        )
    )

    val equips = listOf(
        Equip(
            idEquip = "EQ001",
            nomEquip = "Nebula Core",
            tierEquip = Equip.TierEquip.ELIT,
            descripcio = "Equip principal de desenvolupament de l'estudi.",
            especialitatsEquip = listOf(
                Equip.Especialitat.PROGRAMACIO,
                Equip.Especialitat.DISSENY,
                Equip.Especialitat.ART
            ),
            liderEquip = "Alex Morgan",
            membres = listOf("Alex Morgan", "Sam Lee", "Jordan Smith"),
            pressupostAnual = 850000.0,
            projectesCompletats = 12,
            antiguitatMitjana = 5,
            programadors = 8,
            dissenyadors = 3,
            artistes = 4,
            animadors = 2,
            guionistes = 1,
            testers = 3,
            productors = 1,
            estaActiu = true,
            idsEmpresa = "EMP001",
            idsJocsEquip = mutableListOf("JOC001", "JOC002", "JOC003"),
            imatge = "https://api.dicebear.com/9.x/bottts/png?seed=NebulaCore"
        )
    )

    val jocs = listOf(
        Joc(
            idJoc = "JOC001",
            nom = "Chronicles of Eternity",
            estaEnDesenvolupament = false,
            esUnProjecteImportant = true,
            recursosGastats = 750000f,
            generesJoc = listOf(
                Joc.Genere.ACCIO,
                Joc.Genere.ROL,
                Joc.Genere.AVENTURA
            ),
            sistemesOperatius = listOf("Windows", "Linux", "macOS"),
            plataformes = listOf("PC", "PlayStation", "Xbox"),
            duracioMinuts = 2400,
            pegi = Joc.PEGI.PEGI_16,
            reviews = listOf("Una gran aventura", "Molt bona jugabilitat"),
            jugadors = 250000,
            puntuacioMetacritic = 91,
            dificultat = 7,
            lore = "aventura èpica",
            notaDesenvolupadors = "Projecte principal de l'estudi.",
            preu = 59.99f,
            historialPreus = listOf(59.99f, 49.99f, 39.99f),
            dlcs = listOf("Expansion I", "Expansion II"),
            equip = "EQ001",
            colorFons = "#FF6B35",
            imatge = "https://api.dicebear.com/9.x/identicon/png?seed=NebulaCore"
        ),

        Joc(
            idJoc = "JOC002",
            nom = "Minimal Space",
            estaEnDesenvolupament = true,
            esUnProjecteImportant = false,
            recursosGastats = 0f,
            generesJoc = listOf(Joc.Genere.SIMULACIO),
            sistemesOperatius = emptyList(),
            plataformes = emptyList(),
            duracioMinuts = 0,
            pegi = Joc.PEGI.PEGI_3,
            reviews = emptyList(),
            jugadors = 0,
            puntuacioMetacritic = 0,
            dificultat = 1,
            lore = "",
            notaDesenvolupadors = "",
            preu = 0f,
            historialPreus = emptyList(),
            dlcs = emptyList(),
            equip = "EQ001",
            colorFons = "#4361EE",
            imatge = "https://api.dicebear.com/9.x/adventurer/png?seed=NebulaCore"
        ),

        Joc(
            idJoc = "JOC003",
            nom = "The Infinite and Extraordinary Adventures Beyond the Known Universe",
            estaEnDesenvolupament = true,
            esUnProjecteImportant = true,
            recursosGastats = 999999999f,
            generesJoc = listOf(
                Joc.Genere.SUPERVIVENCIA,
                Joc.Genere.TERROR
            ),
            sistemesOperatius = listOf("Windows"),
            plataformes = listOf("PC"),
            duracioMinuts = Int.MAX_VALUE,
            pegi = Joc.PEGI.PEGI_18,
            reviews = emptyList(),
            jugadors = 0,
            puntuacioMetacritic = 100,
            dificultat = 10,
            lore = "Un univers immens amb una història especialment extensa... ".repeat(100),
            notaDesenvolupadors = "Projecte experimental.",
            preu = 0f,
            historialPreus = emptyList(),
            dlcs = emptyList(),
            equip = "EQ001",
            colorFons = "#9B5DE5",
            imatge = "https://api.dicebear.com/9.x/bottts/png?seed=NebulaCore"
        )
    )
}