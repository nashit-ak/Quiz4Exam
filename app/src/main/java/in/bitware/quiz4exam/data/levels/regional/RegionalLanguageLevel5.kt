package `in`.bitware.quiz4exam.data.levels.regional

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 5: Mundari Language & Folklore
 */
object RegionalLanguageLevel5 {
    const val TOPIC_EN = "Mundari Language & Folklore"
    const val TOPIC_HI = "मुंडारी भाषा एवं लोक-संस्कृति"

    val questions: List<Question> = listOf(
        Question(
            id = 441,
            questionText = "Who compiled the monumental 15-volume 'Encyclopaedia Mundarica'?",
            options = listOf("Father John Baptist Hoffmann", "Father Lievens", "S.C. Roy", "Father De Smet"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Jesuit priest J.B. Hoffmann dedicated decades to writing the 'Encyclopaedia Mundarica' (published 1930–1950), documenting Munda life, grammar, and customs."
        ),
        Question(
            id = 442,
            questionText = "What is the sacred grove of worship in a Munda village called?",
            options = listOf("Sarna (Jaher)", "Akhra", "Giti-Ora", "Sasan"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "The sacred cluster of Sal trees where tribal deities reside and are worshipped during Sarhul is called the Sarna."
        ),
        Question(
            id = 443,
            questionText = "Who authored the historic anthropology book 'The Mundas and Their Country' in 1912?",
            options = listOf("Sarat Chandra Roy (S.C. Roy)", "Verrier Elwin", "K.S. Singh", "L.P. Vidyarthi"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "S.C. Roy, known as the father of Indian anthropology, authored the seminal ethnography 'The Mundas and Their Country'."
        ),
        Question(
            id = 444,
            questionText = "In Mundari society, the burial ground containing megalithic stone slabs is called:",
            options = listOf("Sasan (Sasan-diri)", "Akhra", "Jaher", "Kili"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "'Sasan' is the ancestral bone-burial ground where massive memorial stone slabs called 'Sasandiri' are erected for clan members."
        ),
        Question(
            id = 445,
            questionText = "What is the primary village dancing and community meeting ground called in Munda culture?",
            options = listOf("Akhra", "Giti-Ora", "Dhumkuria", "Panchayat"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "The Akhra is the open circular ground in the center of the tribal village used for evening dances, festivals, and judicial panchayats."
        ),
        Question(
            id = 446,
            questionText = "Dr. Ram Dayal Munda was awarded the Padma Shri in 2010 for his contributions to which fields?",
            options = listOf("Tribal Music, Art & Indigenous Culture", "Sports", "Medicine", "Civil Engineering"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Dr. Ram Dayal Munda was a scholar, musician, and former Vice-Chancellor of Ranchi University who brought Munda cultural music to global forums."
        ),
        Question(
            id = 447,
            questionText = "The ancestral clan or exogamous lineage among the Mundas is termed:",
            options = listOf("Kili", "Parha", "Manki", "Hatu"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Munda society is strictly divided into exogamous totemic clans known as 'Kili' (e.g., Horo, Purty, Topno, Kandulna)."
        ),
        Question(
            id = 448,
            questionText = "What script was developed in the early 20th century by Rohidas Singh Nag for the Mundari language?",
            options = listOf("Mundari Bani", "Ol Chiki", "Warang Chiti", "Kaithi"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Rohidas Singh Nag invented the 'Mundari Bani' script in 1949 for native Mundari writing."
        ),
        Question(
            id = 449,
            questionText = "'Munda Durang', a prominent compilation of Mundari folk songs, was published by:",
            options = listOf("W.G. Archer", "J.B. Hoffmann", "Ram Dayal Munda", "Dulal Munda"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "British ICS officer W.G. Archer documented and translated extensive tribal folk poetry including 'Munda Durang' (1942)."
        ),
        Question(
            id = 450,
            questionText = "The supreme creator deity in the Mundari spiritual pantheon is:",
            options = listOf("Singbonga", "Marang Buru", "Jaher Era", "Dharme"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Singbonga (associated with the Sun) is venerated as the supreme creator and sustainer of life in Mundari theology."
        )
    )
}
