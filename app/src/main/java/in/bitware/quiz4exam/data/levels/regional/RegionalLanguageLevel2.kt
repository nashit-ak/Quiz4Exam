package `in`.bitware.quiz4exam.data.levels.regional

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 2: Khortha Language & Literature
 */
object RegionalLanguageLevel2 {
    const val TOPIC_EN = "Khortha Language & Literature"
    const val TOPIC_HI = "खोरठा भाषा एवं साहित्य"

    val questions: List<Question> = listOf(
        Question(
            id = 411,
            questionText = "In which geographical region of Jharkhand is the Khortha language predominantly spoken?",
            options = listOf("North Chotanagpur & Santhal Pargana", "Kolhan", "South Chotanagpur", "Singhbhum region"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Khortha is the most widely spoken regional language in Jharkhand, covering districts across North Chotanagpur, Palamu, and Santhal Pargana."
        ),
        Question(
            id = 412,
            questionText = "Who is widely celebrated as the father of modern Khortha literature?",
            options = listOf("Srinivas Panuri", "A.K. Jha", "Sukumar", "B.N. Ohdar"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Srinivas Panuri (1920–1986) of Barwadda (Dhanbad) dedicated his life to establishing modern Khortha literature and poetry."
        ),
        Question(
            id = 413,
            questionText = "Which famous Khortha play was written by Srinivas Panuri based on Mahabharata's character Karna?",
            options = listOf("Karna Khand", "Udbhasal Karna", "Chabi Kathi", "Dahar"),
            correctOptionIndex = 1,
            category = "Regional Language",
            explanation = "'Udbhasal Karna' (The Banished Karna) is a celebrated tragic play in Khortha written by Srinivas Panuri in 1963."
        ),
        Question(
            id = 414,
            questionText = "Who authored the acclaimed Khortha poetry collection titled 'Damodare-k Koray'?",
            options = listOf("Shivnath Pramanik", "Srinivas Panuri", "B.N. Ohdar", "Govind Mahto"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "'Damodare-k Koray' is a historic epic poem composed by Shivnath Pramanik describing the cultural history along the Damodar valley."
        ),
        Question(
            id = 415,
            questionText = "What is the meaning of the Khortha word 'Ghar' or 'Dera'?",
            options = listOf("Home / Residence", "Market", "Field", "Forest"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "In Khortha, 'Ghar' or 'Dera' means dwelling, house, or residence."
        ),
        Question(
            id = 416,
            questionText = "The popular Khortha drama 'Dah' (jealousy) was written by which playwright?",
            options = listOf("Sukumar (Suresh Kumar Vishwakarma)", "Srinivas Panuri", "Dr. A.K. Jha", "Shyam Sundar Mahto"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "'Dah' is a famous social drama depicting familial jealousy written by Sukumar."
        ),
        Question(
            id = 417,
            questionText = "Dr. A.K. Jha propounded which grammatical and philosophical theory for Khortha?",
            options = listOf("Titki and Jharkh catalysis", "Jharma theory", "Matribhasha concept", "Dharohar"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Dr. Ajit Kumar Jha (A.K. Jha) was a linguist who edited the magazine 'Titki' and formalized Khortha scientific grammar."
        ),
        Question(
            id = 418,
            questionText = "In Khortha, what is the traditional collective labor/mutual help system known as?",
            options = listOf("Madait / Bakhra", "Dhumkuria", "Parha", "Kili"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "'Madait' refers to the community tradition of helping fellow villagers in farming and house-building without monetary charges."
        ),
        Question(
            id = 419,
            questionText = "The Khortha magazine 'Luathi' was edited and published by whom?",
            options = listOf("Girdhari Goswami 'Akashkhunti'", "Srinivas Panuri", "B.N. Ohdar", "Bansi Lal Bansi"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "'Luathi' was founded and edited by Girdhari Goswami 'Akashkhunti' to promote upcoming Khortha writers."
        ),
        Question(
            id = 420,
            questionText = "Which Khortha folk song genre is specifically sung during the harvest and winter season?",
            options = listOf("Chhata Parav Geet", "Bhaduriya", "Ghechua", "Alha"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Songs associated with Sohrai, Chhata, and winter harvest festivals are prominent markers of Khortha folk life."
        )
    )
}
