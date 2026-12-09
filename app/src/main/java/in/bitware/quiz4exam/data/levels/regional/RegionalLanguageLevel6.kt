package `in`.bitware.quiz4exam.data.levels.regional

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 6: Kurukh (Oraon) & Malto Languages
 */
object RegionalLanguageLevel6 {
    const val TOPIC_EN = "Kurukh (Oraon) & Malto Languages"
    const val TOPIC_HI = "कुड़ुख (उरांव) एवं माल्तो भाषाएं"

    val questions: List<Question> = listOf(
        Question(
            id = 451,
            questionText = "The traditional youth dormitory institution of the Oraon tribe is called:",
            options = listOf("Dhumkuria", "Giti-Ora", "Akhra", "Jonkhedpa"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Dhumkuria is the celebrated socio-cultural training institution and dormitory of the Oraon community."
        ),
        Question(
            id = 452,
            questionText = "In an Oraon Dhumkuria, what is the male wing of the dormitory called:",
            options = listOf("Jokh-Erpa", "Pell-Erpa", "Majhi-Erpa", "Kora-Erpa"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "The boys' wing of Dhumkuria is called 'Jokh-Erpa' (led by Dhangar), while the girls' wing is known as 'Pell-Erpa'."
        ),
        Question(
            id = 453,
            questionText = "Who compiled the first comprehensive 'Kurukh-English Dictionary' in 1903?",
            options = listOf("Ferdinand Hahn", "E.H. Whitley", "P.O. Bodding", "Father Lievens"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Rev. Ferdinand Hahn authored 'Kurukh Grammar' (1900) and the 'Kurukh-English Dictionary' (1903), documenting the vocabulary systematically."
        ),
        Question(
            id = 454,
            questionText = "What is the supreme deity called in the traditional Kurukh religion?",
            options = listOf("Dharmesh (Biri-Belas)", "Singbonga", "Marang Buru", "Gosai"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Dharmesh is the supreme omnipotent god in Kurukh belief, symbolized by the white light of the Sun (Biri-Belas)."
        ),
        Question(
            id = 455,
            questionText = "The 'Malto' language is primarily spoken by which primitive vulnerable tribal group (PVTG) in Jharkhand?",
            options = listOf("Sauria Paharia & Mal Paharia", "Birhor", "Asur", "Korwa"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Malto is a northern Dravidian language closely related to Kurukh, spoken in the Rajmahal Hills by the Paharia tribes."
        ),
        Question(
            id = 456,
            questionText = "The village priest in an Oraon village who conducts Sarna rituals is called:",
            options = listOf("Pahan", "Naike", "Deori", "Manjhi"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "The Pahan officiates religious ceremonies, and his assistant who assists in secular tasks is the Pujar or Panbhara."
        ),
        Question(
            id = 457,
            questionText = "In Kurukh folklore, what is the primary story of human creation recited during festivals called?",
            options = listOf("Asur Katha / Lilkhori Khani", "Binti", "Karam Katha", "Damodar Katha"),
            correctOptionIndex = 2,
            category = "Regional Language",
            explanation = "During the Karam festival, the village elder or Pahan recites the traditional moral parable of Karam and Dharam."
        ),
        Question(
            id = 458,
            questionText = "'Tolong Siki', the modern writing system for Kurukh, was officially created in which year?",
            options = listOf("1999", "1985", "1972", "2005"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Dr. Narayan Oraon developed and published the phonetic Tolong Siki script in 1999."
        ),
        Question(
            id = 459,
            questionText = "The traditional confederation of 7, 12, 21, or 22 Oraon villages is called:",
            options = listOf("Parha", "Hatu", "Pargana", "Kili"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "The inter-village governance structure in Oraon customary law is known as the 'Parha Panchayat' presided by the Parha Raja."
        ),
        Question(
            id = 460,
            questionText = "Which Oraon leader initiated the socio-religious spiritual reform that sang hymns in Kurukh?",
            options = listOf("Jatra Bhagat", "Birsa Munda", "Telanga Kharia", "Gaya Munda"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Jatra Bhagat in 1914 composed monotheistic Kurukh devotional bhajans, founding the Tana Bhagat movement."
        )
    )
}
