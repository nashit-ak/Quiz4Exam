package `in`.bitware.quiz4exam.data.levels.regional

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 9: Folk Songs, Dances & Musical Instruments
 */
object RegionalLanguageLevel9 {
    const val TOPIC_EN = "Folk Songs, Dances & Musical Instruments"
    const val TOPIC_HI = "लोकगीत, नृत्य एवं वाद्ययंत्र"

    val questions: List<Question> = listOf(
        Question(
            id = 481,
            questionText = "Which musical percussion instrument made from hollowed wood and animal hide is known as the 'Mother of Jharkhandi Folk Instruments'?",
            options = listOf("Mandar (Mandar / Tumdak')", "Dhol", "Nagara", "Dhaman"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "The Mandar (Tumdak in Santhali) is an ancient earthenware or wooden clay drum regarded as the primary rhythm instrument of Jharkhand tribes."
        ),
        Question(
            id = 482,
            questionText = "What is the traditional stringed instrument of Jharkhand crafted using a hollow bamboo tube and dried coconut shell called?",
            options = listOf("Banam (Kendra)", "Mandar", "Singa", "Bansi"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "The Banam (or Kendra, known as the 'Violin of Jharkhand') is an ancient bowed string instrument made of wood, coconut shell, and animal membrane."
        ),
        Question(
            id = 483,
            questionText = "Which horn/wind instrument made of buffalo horn is sounded during war dances and hunting expeditions?",
            options = listOf("Singa", "Murli", "Shehnai", "Tiriyo"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "The 'Singa' is a curved bugle made from wild buffalo horn, blown during royal hunting (Shikar) and martial Paika performances."
        ),
        Question(
            id = 484,
            questionText = "In which season or festival is the famous 'Agni' dance performed in Jharkhand?",
            options = listOf("During religious penance / Baisakh", "Monsoon rains", "Harvest winter", "Holi celebration"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Agni dance is a devotional spiritual dance performed during Manda puja dedicated to Lord Shiva to pray for early rains and protection."
        ),
        Question(
            id = 485,
            questionText = "The bamboo flute in Mundari and Santhali tribal folklore is traditionally known as:",
            options = listOf("Tiriyo (Rutu)", "Banam", "Singa", "Kartal"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "The native tribal bamboo flute is called 'Tiriyo' in Santhali and 'Rutu' in Mundari, closely linked to romantic and pastoral melodies."
        ),
        Question(
            id = 486,
            questionText = "'Natua' dance of Jharkhand is exclusively performed by:",
            options = listOf("Male performers", "Female performers", "Only children", "Only married couples"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Natua is an energetic traditional acrobatic and physical folk dance performed strictly by male dancers tied with colorful ribbons."
        ),
        Question(
            id = 487,
            questionText = "Which large metallic folk percussion bowl-drum is beaten with two thick wooden sticks during processions and Chhau?",
            options = listOf("Dhumsa (Dhamsa)", "Kendra", "Banam", "Murli"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "The Dhamsa (or Dhumsa) is a giant hemispherical iron bowl kettle-drum that provides thunderous bass rhythm in Chhau and tribal gatherings."
        ),
        Question(
            id = 488,
            questionText = "'Domkach' folk dance is accompanied primarily by which instruments?",
            options = listOf("Dhol, Mandar, and Jhanj", "Harmonium and Tabla", "Sitar and Tanpura", "Singa only"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "The lively, satirical songs and footsteps of Domkach are led by dholak, mandar, and metallic bronze cymbals (jhanj)."
        ),
        Question(
            id = 489,
            questionText = "In Santhali folk dance, what is the hunting dance performed by men armed with bows and arrows called?",
            options = listOf("Disom Sendra / Shikar Dance", "Sohrai Dance", "Baha Dance", "Dasai Dance"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Sendra dance enacts the ancient collective community hunt in the hills, expressing warrior prowess and tribal survival solidarity."
        ),
        Question(
            id = 490,
            questionText = "Which tribal folk dance involves dancers dressing in women's attire during the Dasai (Durga Puja) festival?",
            options = listOf("Dasai Dance (Santhal)", "Domkach", "Paika", "Chhau"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "In Dasai dance, young Santhal men dress in dhotis, hold peacock feathers, and dance from house to house in memory of their ancient hero Chaampa."
        )
    )
}
