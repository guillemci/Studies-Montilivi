# Guerrers

App d'exemple de disseny d'interfícies amb Jetpack Compose. Mostra territoris, clans i guerrers,
i com es navega entre pantalles.

Per obrir-la: **File ▸ Open**, tria la carpeta del projecte i espera que Gradle acabi de sincronitzar.

Aquest README explica com s'ha preparat el projecte fins ara, pas a pas.

## Passos

### 1. Dependències

Les llibreries es declaren al **catàleg de versions**, `gradle/libs.versions.toml`, i es fan servir a
`app/build.gradle.kts`. Per exemple, per afegir Coil:

```toml
# gradle/libs.versions.toml
[versions]
coil = "3.3.0"

[libraries]
coil-compose = { group = "io.coil-kt.coil3", name = "coil-compose", version.ref = "coil" }
```

```kotlin
// app/build.gradle.kts
dependencies {
    implementation(libs.coil.compose)
}
```

Els guions del nom es converteixen en punts: `coil-compose` passa a ser `libs.coil.compose`.
Després de cada canvi, prem **Sync Now** (a la barra que apareix a dalt de l'editor).

| Llibreria | Per a què |
|---|---|
| `navigation-compose` | Navegar entre pantalles |
| `kotlinx-serialization-json` + plugin `kotlin.serialization` | Rutes de navegació amb `@Serializable` i lectura de JSON |
| `material-icons-extended` | Totes les icones de Material Design |
| `material3-adaptive` | Saber la mida de la finestra per adaptar la navegació |
| `coil-compose` + `coil-network-okhttp` | Carregar imatges d'Internet amb `AsyncImage` |

Un **plugin** es declara a la secció `[plugins]` del catàleg i s'activa en dos llocs:
al `build.gradle.kts` de l'arrel amb `apply false`, i al de l'app sense.

```kotlin
// build.gradle.kts (arrel)
plugins {
    alias(libs.plugins.kotlin.serialization) apply false
}

// app/build.gradle.kts
plugins {
    alias(libs.plugins.kotlin.serialization)
}
```

Per descarregar imatges, l'app necessita permís per accedir a Internet. Es demana a
`app/src/main/AndroidManifest.xml`, abans de `<application>`:

```xml
<uses-permission android:name="android.permission.INTERNET" />
```

### 2. Dades i model

Les dades venen del projecte **DadesFake** (mòdul M9). Són 10 territoris, 50 clans i 1.000 guerrers,
ja relacionats entre ells per id.

El fitxer `dades.json` és a `res/raw/`, la carpeta per als fitxers que l'app llegeix tal com són:

1. Botó dret a `res` ▸ **New ▸ Android Resource Directory**.
2. A **Resource type**, tria **raw** i prem **OK**.
3. Copia-hi el fitxer. El nom segueix les mateixes normes que tots els recursos: minúscules,
   xifres i `_`. Des del codi és `R.raw.dades`.

El paquet `model/` té les classes que representen el JSON. Totes porten `@Serializable`, perquè
`kotlinx.serialization` les pugui omplir a partir del JSON.

| Classe | Què és |
|---|---|
| `ConjuntDeDades` | El fitxer sencer: les tres llistes |
| `Territori` | Un territori, amb el tipus, el clima, la foto i la galeria |
| `Clan` | Un clan, amb el líder, els membres, els aliats i els enemics |
| `Guerrer` | Un guerrer, amb les estadístiques, l'equipament i l'historial de batalles |

Les relacions es fan per id: un `Clan` té `idTerritori` i `idsMembres`, un `Guerrer` té `idClan`...
Els comentaris de cada classe expliquen el rang de valors de cada camp.

### 3. Icones

`res/drawable/` té una icona vectorial per a cada valor de cada enumeració (53 en total).
El nom és sempre `categoria_valor`, en minúscula:

| Prefix | Enumeració |
|---|---|
| `rang_` | `Guerrer.Rang` |
| `equipament_` | `Guerrer.Equipament` |
| `habilitat_` | `Guerrer.Habilitat` |
| `filosofia_` | `Clan.Filosofia` |
| `tradicio_` | `Clan.Tradicio` |
| `clima_` | `Territori.Clima` |
| `terreny_` | `Territori.TipusTerritori` |

Les icones són **siluetes d'un sol color, sense marc ni fons**, i els detalls són forats
transparents. El color i la forma de la insígnia els posa Compose:

```kotlin
Icon(
    painter = painterResource(R.drawable.rang_cap),
    contentDescription = "Cap",
    tint = MaterialTheme.colorScheme.primary
)
```

Si es dibuixen amb `Image`, cal `colorFilter = ColorFilter.tint(...)`; si no, surten negres.

La carpeta `recursos/`, fora de l'app, té els originals:

- `recursos/icones/`: les 53 icones en SVG, amb el mateix nom que el drawable.
- `recursos/galeria-icones.html`: una pàgina que mostra cada icona sola i dins de quatre insígnies
  de formes i colors diferents (rodona, hexagonal, penó i cantonades tallades). Obre-la amb el navegador.

Els SVG s'han convertit a `res/drawable/` tal com explica la guia [D'SVG a recurs vectorial](#guia-dsvg-a-recurs-vectorial).

### 4. Textos de les enumeracions

`res/values/strings.xml` té el text de cada valor de cada enumeració. El nom del text és el mateix
que el de la icona:

```xml
<string name="rang_vetera">Veterà</string>
<string name="equipament_pocio_curacio">Poció de curació</string>
```

```kotlin
Text(stringResource(R.string.rang_vetera))        // «Veterà»
Icon(painterResource(R.drawable.rang_vetera), ...)
```

També hi ha els resultats de les batalles (`resultat_victoria`...), que no tenen icona.

A `strings.xml`, l'apòstrof s'ha d'escriure `\'`: `<string name="exemple">L\'escut</string>`.

### 5. Logo, fonts i icona de l'app

- `res/drawable/logo_montilivi.xml`: el logo de l'institut, en blanc, per posar-lo sobre un fons de color.
  És un recurs vectorial, com les icones.
- `res/font/`: dues fonts de Google Fonts, amb llicència OFL (les llicències són a `recursos/fonts/`).
  Com s'han afegit: [Importar una font](#guia-importar-una-font).
  - **Black Ops One** (`black_ops_one`): lletra de plantilla militar, per a títols. Només té un gruix.
  - **Barlow** (`barlow_regular`, `barlow_medium`, `barlow_semibold`, `barlow_bold`): per als textos.
- Icona de l'app: les espases creuades sobre gris fosc. Com s'ha fet:
  [Icona de l'app](#guia-icona-de-lapp).

Les fonts ja són als estils de text del tema (`ui/theme/Type.kt`). Cada estil de Material 3 manté
la seva mida i el seu gruix i només en canvia la font:

| Estils | Font | Per a què |
|---|---|---|
| `display...`, `headline...`, `titleLarge` | Black Ops One | Títols grans, títol de la barra superior |
| `titleMedium`, `titleSmall` | Barlow | Títols de targetes i de seccions |
| `body...` | Barlow | Textos |
| `label...` | Barlow | Botons, etiquetes, *chips* |

Un `Text` sense estil fa servir `bodyLarge`. Per triar-ne un altre:

```kotlin
Text("Clan dels Llops", style = MaterialTheme.typography.headlineMedium)
```

## Guia: d'SVG a recurs vectorial

Android no fa servir fitxers SVG directament: els converteix en un **VectorDrawable**, un fitxer XML
que es desa a `res/drawable/`. Android Studio fa la conversió.

### Una sola icona: Vector Asset

1. A la vista **Android** del projecte, fes clic amb el botó dret a la carpeta `res`.
2. Tria **New ▸ Vector Asset**.
3. A **Asset Type**, marca **Local file (SVG, PSD)**.
4. A **Path**, tria el fitxer `.svg` (per exemple, `recursos/icones/equipament_escut.svg`).
5. A **Name**, escriu el nom del recurs. Només pot tenir minúscules, xifres i `_`, i no pot
   començar amb una xifra: `equipament_escut` és correcte, `Equipament-Escut` no.
6. Deixa la resta d'opcions com estan. **Size** és la mida per defecte (aquí, 48 × 48 dp),
   però a Compose la mida la decideix el `Modifier.size(...)`.
7. Prem **Next**. Comprova que **Res Directory** és `main` i que la sortida és
   `drawable/equipament_escut.xml`.
8. Prem **Finish**. El fitxer apareix a `res/drawable/`.

Si l'SVG té alguna cosa que Android no sap convertir (text, filtres, alguns degradats...),
la finestra mostra un avís a baix.

### Moltes icones de cop: Resource Manager

1. Obre **View ▸ Tool Windows ▸ Resource Manager**.
2. Prem el botó **+** i tria **Import Drawables**.
3. Selecciona tots els `.svg` que vulguis importar.
4. Revisa els noms de la llista (s'agafen del nom del fitxer) i prem **Next** i **Import**.

### Fer servir la icona

```kotlin
Icon(
    painter = painterResource(R.drawable.equipament_escut),
    contentDescription = "Escut",
    tint = Color(0xFFD4AF37),
    modifier = Modifier.size(32.dp)
)
```

Per veure el resultat sense executar l'app, obre l'XML a Android Studio: el panell de la dreta
en mostra una previsualització.

## Guia: importar una font

Les fonts es desen a `res/font/` i Compose les fa servir a través d'una `FontFamily`.

### 1. Aconseguir els fitxers

1. Busca la font a [Google Fonts](https://fonts.google.com) (totes són lliures) i prem
   **Get font ▸ Download all**.
2. Descomprimeix el `.zip`. Si hi ha una carpeta `static/`, agafa els fitxers d'allà: són un fitxer
   per gruix (`Barlow-Regular.ttf`, `Barlow-Bold.ttf`...), que és el que necessita Android.
3. Tria només els gruixos que faràs servir. Cada fitxer ocupa espai dins de l'app.

### 2. Afegir-los al projecte

1. Si encara no hi ha la carpeta `res/font/`: botó dret a `res` ▸ **New ▸ Android Resource Directory**,
   a **Resource type** tria **font** i prem **OK**.
2. Copia els `.ttf` (o `.otf`) a `res/font/`. Pots arrossegar-los a la vista **Project**.
3. Canvia'ls el nom: només minúscules, xifres i `_`. `Barlow-SemiBold.ttf` ha de ser
   `barlow_semibold.ttf`. Amb guions o majúscules, el projecte no compila.

### 3. Crear la família

A `ui/theme/Type.kt`, una `FontFamily` agrupa els fitxers i diu quin gruix és cadascun:

```kotlin
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight

val Barlow = FontFamily(
    Font(R.font.barlow_regular, FontWeight.Normal),
    Font(R.font.barlow_medium, FontWeight.Medium),
    Font(R.font.barlow_semibold, FontWeight.SemiBold),
    Font(R.font.barlow_bold, FontWeight.Bold),
)

val BlackOpsOne = FontFamily(Font(R.font.black_ops_one))
```

Amb `fontWeight = FontWeight.Bold`, Compose agafa sol el fitxer `barlow_bold`.

### 4. Fer-la servir

En un sol text:

```kotlin
Text("Clan dels Llops", fontFamily = BlackOpsOne, fontSize = 28.sp)
```

O a tota l'app, posant-la als estils de `Typography` (també a `Type.kt`):

```kotlin
val Typography = Typography(
    titleLarge = TextStyle(fontFamily = BlackOpsOne, fontSize = 22.sp),
    bodyLarge = TextStyle(fontFamily = Barlow, fontSize = 16.sp),
)
```

Si fas servir una font d'una altra web, comprova'n la llicència: no totes es poden posar dins d'una app.

## Guia: icona de l'app

La icona de l'app és una **icona adaptativa**: un primer pla (el dibuix) i un fons, en dues capes.
Cada mòbil la retalla amb la seva forma (cercle, quadrat arrodonit...).

1. Botó dret a `res` ▸ **New ▸ Image Asset**.
2. A **Icon Type**, tria **Launcher Icons (Adaptive and Legacy)** i deixa el nom `ic_launcher`.
3. Pestanya **Foreground Layer**: a **Asset Type** tria **Image** i, a **Path**, l'SVG del dibuix
   (aquí, `recursos/icones/habilitat_combat.svg`). Mou **Resize** fins que el dibuix quedi dins
   del cercle de la zona segura: el que en surti es pot retallar.
4. Pestanya **Background Layer**: a **Asset Type** tria **Color** i escriu el color (aquí, `#2B2F33`).
5. Prem **Next** i **Finish**. Android Studio crea:
   - `drawable/ic_launcher_foreground.xml`: el dibuix;
   - `values/ic_launcher_background.xml`: el color de fons;
   - `mipmap-anydpi/ic_launcher.xml` i `ic_launcher_round.xml`: la icona, que junta les dues capes.
6. Per canviar el color del dibuix, obre `drawable/ic_launcher_foreground.xml` i canvia
   l'`android:fillColor` del `<path>` (aquí, `#FFC9A44C`).

El manifest ja hi apunta (`android:icon="@mipmap/ic_launcher"`), i no cal tocar-lo.
