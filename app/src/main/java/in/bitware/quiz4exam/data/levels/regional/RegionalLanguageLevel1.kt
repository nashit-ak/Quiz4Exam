package `in`.bitware.quiz4exam.data.levels.regional

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 1: Linguistic Classification & Overview
 */
object RegionalLanguageLevel1 {
    const val TOPIC_EN = "Linguistic Classification & Overview"
    const val TOPIC_HI = "भाषाई वर्गीकरण एवं परिचय"

    val questions: List<Question> = listOf(
        Question(
            id = 401,
            questionText = "Into how many major language families are the languages of Jharkhand primarily classified?",
            options = listOf("2", "3", "4", "5"),
            correctOptionIndex = 1,
            category = "Regional Language",
            explanation = "The languages of Jharkhand belong to 3 main families: Austro-Asiatic (Munda family), Dravidian (Kurukh, Malto), and Indo-Aryan (Sadani languages like Nagpuri, Khortha, Kurmali, Panchpargania)."
        ),
        Question(
            id = 402,
            questionText = "Which tribal language of Jharkhand is written in the 'Ol Chiki' script?",
            options = listOf("Santhali", "Mundari", "Ho", "Kharia"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Santhali is officially written in the Ol Chiki script, which was invented by Pandit Raghunath Murmu."
        ),
        Question(
            id = 403,
            questionText = "In which year was Santhali included in the Eighth Schedule of the Indian Constitution?",
            options = listOf("1992", "2000", "2003", "2011"),
            correctOptionIndex = 2,
            category = "Regional Language",
            explanation = "Santhali was included in the Eighth Schedule via the 92nd Constitutional Amendment Act of 2003 (enacted in 2004)."
        ),
        Question(
            id = 404,
            questionText = "The language 'Kurukh' (Uraon) belongs to which language family?",
            options = listOf("Dravidian", "Austro-Asiatic", "Indo-Aryan", "Tibeto-Burman"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Kurukh (spoken by the Oraon tribe) and Malto (spoken by Sauria Paharia) belong to the northern branch of the Dravidian language family."
        ),
        Question(
            id = 405,
            questionText = "Who invented the 'Warang Chiti' script for the Ho language?",
            options = listOf("Lako Bodra", "Pandit Raghunath Murmu", "Jaipal Singh Munda", "Ram Dayal Munda"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Lako Bodra invented the Warang Chiti script in the mid-20th century to write and preserve the Ho tribal language."
        ),
        Question(
            id = 406,
            questionText = "The 'Sadani' language group of Jharkhand includes which set of languages?",
            options = listOf(
                "Khortha, Nagpuri, Kurmali, Panchpargania",
                "Santhali, Mundari, Ho, Kharia",
                "Kurukh, Malto, Gondi, Kui",
                "Bhojpuri, Magahi, Maithili, Angika"
            ),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "The indigenous non-tribal or regional Indo-Aryan languages of Jharkhand are collectively known as the Sadani languages."
        ),
        Question(
            id = 407,
            questionText = "Which script is traditionally associated with historical writings in Nagpuri and Khortha?",
            options = listOf("Kaithi and Devanagari", "Ol Chiki", "Warang Chiti", "Roman"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Before the widespread adoption of Devanagari, historical deeds, songs, and legal records in Nagpuri and Khortha were written in the Kaithi script."
        ),
        Question(
            id = 408,
            questionText = "Mundari language belongs to which branch of the Austro-Asiatic family?",
            options = listOf("Munda sub-branch", "Mon-Khmer branch", "Tibetan branch", "Dravidian branch"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Mundari belongs to the northern Munda subgroup of the Austro-Asiatic linguistic super-family."
        ),
        Question(
            id = 409,
            questionText = "'Tolong Siki' script was developed for which tribal language?",
            options = listOf("Kurukh (Oraon)", "Kharia", "Birhor", "Malto"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Tolong Siki script was developed by Dr. Narayan Oraon in 1999 for writing the Kurukh language."
        ),
        Question(
            id = 410,
            questionText = "The 'Kharia' language belongs to which language family?",
            options = listOf("Austro-Asiatic", "Dravidian", "Indo-Aryan", "Sino-Tibetan"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Kharia belongs to the South Munda group within the Austro-Asiatic language family, primarily spoken in Simdega and Gumla."
        )
    )
}
