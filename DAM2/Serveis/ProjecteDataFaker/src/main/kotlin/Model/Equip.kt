import kotlinx.serialization.Serializable
import org.example.Model.Empresa
import org.example.Model.Joc

@Serializable
data class Equip(
    //Identificacio
    val idEquip: String,
    val nomEquip: String,
    val tierEquip: TierEquip,

    //Informacio general
    val descripcio: String,
    val especialitatsEquip: List<Especialitat>,

    //Personal

    val liderEquip: String,
    val membres: List<String>,

    //Distribució de rols
    val pressupostAnual: Double,
    val projectesCompletats: Int,
    val antiguitatMitjana: Int,
    val programadors: Int,
    val dissenyadors: Int,
    val artistes: Int,
    val animadors: Int,
    val guionistes: Int,
    val testers: Int,
    val productors: Int,

    //Altres
    val fotoEquip: String,

    //Estat i organitzacio
    val estaActiu: Boolean,

    //Relacions classes
    val idsEmpresa: String, //FER
    val idsJocsEquip: MutableList<String> = mutableListOf(), //FER
) {
    val totalTreballadors: Int
        get() = membres.size
}

@Serializable
enum class Especialitat {
    PROGRAMACIO,
    DISSENY,
    ART,
    ANIMACIO,
    GUIO,
    TESTING,
    PRODUCCIO,
    SO,
    MUSICA,
    GAMEPLAY,
    MODELATGE_3D,
    UI_UX
}

@Serializable
enum class TierEquip {
    ELIT,
    EXPERT,
    AVANCAT,
    STANDARD
}