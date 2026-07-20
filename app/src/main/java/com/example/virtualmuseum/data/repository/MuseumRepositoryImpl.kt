package com.example.virtualmuseum.data.repository

import com.example.virtualmuseum.R
import com.example.virtualmuseum.domain.model.Exhibit
import com.example.virtualmuseum.domain.model.ExhibitCategory

/**
 * DIP - Implementación concreta del repositorio.
 * Provee datos simulados de 15 piezas históricas del museo virtual con imágenes reales.
 */
class MuseumRepositoryImpl : MuseumRepository {

    private val exhibits = listOf(
        Exhibit(
            id = 1,
            name = "La Mona Lisa",
            category = ExhibitCategory.ART,
            description = "La Gioconda, conocida popularmente como La Mona Lisa, es una pintura al óleo sobre tabla de álamo pintada por Leonardo da Vinci. Es considerada la obra pictórica más famosa del mundo y ha cautivado a millones de visitantes en el Museo del Louvre.",
            historicalDate = "1503 - 1519",
            additionalInfo = "Técnica: Óleo sobre tabla de álamo. Dimensiones: 77 cm × 53 cm. Ubicación actual: Museo del Louvre, París, Francia. Es notable por la expresión enigmática del rostro de la mujer retratada y por el uso magistral del sfumato.",
            imageResId = R.drawable.mona_lisa
        ),
        Exhibit(
            id = 2,
            name = "David de Miguel Ángel",
            category = ExhibitCategory.ART,
            description = "El David es una escultura de mármol blanco de 5.17 metros de altura realizada por Miguel Ángel Buonarroti. Representa al héroe bíblico David en el momento previo a enfrentarse con Goliat. Es un símbolo del Renacimiento italiano y de la belleza ideal del cuerpo humano.",
            historicalDate = "1501 - 1504",
            additionalInfo = "Material: Mármol de Carrara. Altura: 5.17 metros. Ubicación actual: Galería de la Academia, Florencia, Italia. Miguel Ángel tenía solo 26 años cuando comenzó esta obra maestra.",
            imageResId = R.drawable.david
        ),
        Exhibit(
            id = 3,
            name = "La Noche Estrellada",
            category = ExhibitCategory.ART,
            description = "La noche estrellada es una obra maestra del postimpresionismo pintada por Vincent van Gogh. Muestra la vista desde la ventana de su habitación en el sanatorio de Saint-Rémy-de-Provence, con un cielo nocturno turbulento lleno de estrellas arremolinadas y un pueblo tranquilo debajo.",
            historicalDate = "Junio 1889",
            additionalInfo = "Técnica: Óleo sobre lienzo. Dimensiones: 73.7 cm × 92.1 cm. Ubicación actual: Museo de Arte Moderno (MoMA), Nueva York. Van Gogh pintó esta obra durante su estancia en el hospital psiquiátrico.",
            imageResId = R.drawable.starry_night
        ),
        Exhibit(
            id = 4,
            name = "Máquina Analítica de Babbage",
            category = ExhibitCategory.TECHNOLOGY,
            description = "La Máquina Analítica fue diseñada por Charles Babbage como un computador mecánico de propósito general. Aunque nunca se completó durante su vida, su diseño contenía todos los elementos fundamentales de un computador moderno: unidad aritmético-lógica, flujo de control y memoria.",
            historicalDate = "1837",
            additionalInfo = "Diseñador: Charles Babbage. Ada Lovelace escribió el primer algoritmo destinado a ser procesado por esta máquina, convirtiéndose en la primera programadora de la historia. El diseño incluía más de 25,000 piezas mecánicas.",
            imageResId = R.drawable.babbage_engine
        ),
        Exhibit(
            id = 5,
            name = "Telescopio Espacial Hubble",
            category = ExhibitCategory.TECHNOLOGY,
            description = "El Telescopio Espacial Hubble es un telescopio que orbita en el exterior de la atmósfera terrestre. Ha proporcionado algunas de las imágenes más detalladas del espacio profundo, revolucionando nuestra comprensión del universo, incluyendo la edad del universo y la existencia de la energía oscura.",
            historicalDate = "Lanzado el 24 de abril de 1990",
            additionalInfo = "Agencia: NASA/ESA. Órbita: 547 km sobre la Tierra. Longitud: 13.2 metros. Peso: 11,110 kg. Ha realizado más de 1.5 millones de observaciones astronómicas desde su lanzamiento.",
            imageResId = R.drawable.hubble
        ),
        Exhibit(
            id = 6,
            name = "ENIAC",
            category = ExhibitCategory.TECHNOLOGY,
            description = "ENIAC (Electronic Numerical Integrator and Computer) fue la primera computadora electrónica de propósito general. Ocupaba una habitación entera, pesaba 30 toneladas y consumía 150 kilovatios de electricidad. Fue diseñada para calcular tablas de tiro de artillería para el ejército de Estados Unidos.",
            historicalDate = "1945",
            additionalInfo = "Diseñadores: John Presper Eckert y John William Mauchly. Contenía 17,468 tubos de vacío, 70,000 resistencias y 10,000 condensadores. Podía realizar 5,000 sumas por segundo, una velocidad revolucionaria para su época.",
            imageResId = R.drawable.eniac
        ),
        Exhibit(
            id = 7,
            name = "Piedra de Rosetta",
            category = ExhibitCategory.HISTORY,
            description = "La Piedra de Rosetta es una estela de granodiorita que contiene un decreto publicado en Menfis en el año 196 a.C. El decreto aparece en tres escrituras distintas: jeroglíficos egipcios, escritura demótica y griego antiguo. Fue la clave para descifrar los jeroglíficos egipcios.",
            historicalDate = "196 a.C.",
            additionalInfo = "Material: Granodiorita. Dimensiones: 114.4 cm × 72.3 cm × 27.9 cm. Peso: 760 kg. Ubicación actual: Museo Británico, Londres. Fue descubierta por soldados franceses durante la campaña de Napoleón en Egipto.",
            imageResId = R.drawable.rosetta_stone
        ),
        Exhibit(
            id = 8,
            name = "Código de Hammurabi",
            category = ExhibitCategory.HISTORY,
            description = "El Código de Hammurabi es uno de los conjuntos de leyes más antiguos que se han encontrado. Fue creado por el rey Hammurabi de Babilonia y contiene 282 leyes talladas en una estela de diorita negra. Establece reglas para la vida comercial, familiar, laboral y criminal de la antigua Babilonia.",
            historicalDate = "Aproximadamente 1754 a.C.",
            additionalInfo = "Material: Basalto negro. Altura: 2.25 metros. Ubicación actual: Museo del Louvre, París. La parte superior de la estela muestra al rey Hammurabi recibiendo las leyes del dios Shamash, el dios de la justicia.",
            imageResId = R.drawable.hammurabi
        ),
        Exhibit(
            id = 9,
            name = "Pergaminos del Mar Muerto",
            category = ExhibitCategory.HISTORY,
            description = "Los Manuscritos del Mar Muerto son una colección de textos antiguos descubiertos entre 1947 y 1956 en cuevas cerca del Mar Muerto. Incluyen las copias más antiguas conocidas de los libros de la Biblia hebrea y otros textos religiosos y seculares de gran importancia histórica.",
            historicalDate = "Siglo III a.C. - Siglo I d.C.",
            additionalInfo = "Cantidad: Aproximadamente 981 manuscritos. Idiomas: Hebreo, arameo y griego. Ubicación: Santuario del Libro, Museo de Israel, Jerusalén. Fueron encontrados por pastores beduinos en las cuevas de Qumrán.",
            imageResId = R.drawable.dead_sea_scrolls
        ),
        Exhibit(
            id = 10,
            name = "Modelo de ADN",
            category = ExhibitCategory.SCIENCE,
            description = "El modelo de la doble hélice del ADN propuesto por James Watson y Francis Crick revolucionó la biología molecular. Esta estructura tridimensional del ácido desoxirribonucleico reveló cómo se almacena y transmite la información genética en todos los seres vivos.",
            historicalDate = "1953",
            additionalInfo = "El descubrimiento se basó parcialmente en datos de difracción de rayos X obtenidos por Rosalind Franklin. Watson y Crick recibieron el Premio Nobel de Fisiología o Medicina en 1962.",
            imageResId = R.drawable.dna_model
        ),
        Exhibit(
            id = 11,
            name = "Péndulo de Foucault",
            category = ExhibitCategory.SCIENCE,
            description = "El Péndulo de Foucault es un experimento diseñado por el físico francés Léon Foucault para demostrar la rotación de la Tierra. Consiste en un péndulo largo y pesado que, al oscilar libremente, aparenta cambiar su plano de oscilación debido a la rotación terrestre bajo él.",
            historicalDate = "1851",
            additionalInfo = "La primera demostración pública se realizó en el Panteón de París con un péndulo de 67 metros de longitud y una esfera de 28 kg.",
            imageResId = R.drawable.foucault
        ),
        Exhibit(
            id = 12,
            name = "Tabla Periódica",
            category = ExhibitCategory.SCIENCE,
            description = "La tabla periódica original de Dmitri Mendeléyev organizó los elementos químicos conocidos por su peso atómico y propiedades químicas similares. Su genialidad radicó en dejar espacios vacíos para elementos aún no descubiertos, prediciendo correctamente sus propiedades.",
            historicalDate = "1869",
            additionalInfo = "Mendeléyev predijo la existencia del galio (descubierto en 1875), escandio (1879) y germanio (1886). La versión actual contiene 118 elementos confirmados.",
            imageResId = R.drawable.periodic_table
        ),
        Exhibit(
            id = 13,
            name = "Guernica de Picasso",
            category = ExhibitCategory.ART,
            description = "Guernica es un famoso cuadro de Pablo Picasso que representa los horrores del bombardeo de la ciudad vasca de Guernica durante la Guerra Civil Española. La obra, en blanco, negro y gris, es un poderoso símbolo antibelicista y una de las pinturas más reconocidas del siglo XX.",
            historicalDate = "1937",
            additionalInfo = "Técnica: Óleo sobre lienzo. Dimensiones: 349.3 cm × 776.6 cm. Ubicación actual: Museo Reina Sofía, Madrid, España.",
            imageResId = R.drawable.guernica
        ),
        Exhibit(
            id = 14,
            name = "Imprenta de Gutenberg",
            category = ExhibitCategory.TECHNOLOGY,
            description = "La imprenta de tipos móviles de Johannes Gutenberg revolucionó la producción de libros en Europa. Antes de su invención, los libros se copiaban a mano o se imprimían con bloques de madera tallados. La imprenta permitió la producción masiva de textos y democratizó el acceso al conocimiento.",
            historicalDate = "Aproximadamente 1440",
            additionalInfo = "El primer libro importante impreso fue la Biblia de Gutenberg (1455), de la cual se produjeron aproximadamente 180 copias.",
            imageResId = R.drawable.gutenberg
        ),
        Exhibit(
            id = 15,
            name = "Brújula China Antigua",
            category = ExhibitCategory.HISTORY,
            description = "La brújula magnética fue inventada en China durante la dinastía Han y originalmente se utilizaba para la adivinación y la geomancia (feng shui). Posteriormente se adaptó para la navegación marítima, transformando la exploración y el comercio mundial para siempre.",
            historicalDate = "Siglo II a.C.",
            additionalInfo = "Las primeras brújulas usaban un trozo de magnetita natural (lodestone) que se colocaba sobre una superficie lisa.",
            imageResId = R.drawable.compass
        )
    )

    override fun getAllExhibits(): List<Exhibit> = exhibits

    override fun getExhibitById(id: Int): Exhibit? = exhibits.find { it.id == id }

    override fun getExhibitsByCategory(category: ExhibitCategory): List<Exhibit> =
        exhibits.filter { it.category == category }

    override fun getFeaturedExhibit(): Exhibit = exhibits.first()

    override fun searchExhibits(query: String): List<Exhibit> {
        if (query.isBlank()) return exhibits
        val lowerQuery = query.lowercase()
        return exhibits.filter { exhibit ->
            exhibit.name.lowercase().contains(lowerQuery) ||
                    exhibit.category.displayName.lowercase().contains(lowerQuery) ||
                    exhibit.description.lowercase().contains(lowerQuery)
        }
    }
}
