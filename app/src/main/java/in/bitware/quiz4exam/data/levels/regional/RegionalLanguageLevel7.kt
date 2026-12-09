package `in`.bitware.quiz4exam.data.levels.regional

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 7: Ho, Kharia & Minor Tribal Dialects
 */
object RegionalLanguageLevel7 {
    const val TOPIC_EN = "Ho, Kharia & Minor Tribal Dialects"
    const val TOPIC_HI = "हो, खड़िया एवं अन्य जनजातीय बोलियां"

    val questions: List<Question> = listOf(
        Question(
            id = 461,
            questionText = "The 'Ho' language is concentrated mostly in which administrative district/region of Jharkhand?",
            options = listOf("West Singhbhum (Kolhan)", "Palamu", "Santhal Pargana", "Hazaribagh"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "The Ho indigenous population is densely located across the Kolhan division, particularly around Chaibasa in West Singhbhum."
        ),
        Question(
            id = 462,
            questionText = "In the Ho socio-political governance system, the head of a cluster of villages is called:",
            options = listOf("Manki", "Munda", "Manjhi", "Pahan"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Under the traditional Manki-Munda system, the village head is the 'Munda' and the head of a cluster (pir) of villages is the 'Manki'."
        ),
        Question(
            id = 463,
            questionText = "The prime agricultural festival of the Ho community celebrating the new crop harvest is:",
            options = listOf("Mage Parab", "Sarhul", "Sohrai", "Tusu"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Mage Parab is the most important harvest festival of the Ho tribe, celebrated in the month of Magh with music and ritual dance."
        ),
        Question(
            id = 464,
            questionText = "The traditional Kharia community is classified into which three main divisions?",
            options = listOf(
                "Dudh Kharia, Dhelki Kharia, and Hill (Pahari) Kharia",
                "Santhal, Munda, Ho",
                "Paharia, Mal, Sauria",
                "Jokh, Pell, Dhangar"
            ),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Kharia tribe comprises three distinct branches: Hill Kharia (forest-dwelling), Dhelki Kharia, and Dudh Kharia (most socially advanced)."
        ),
        Question(
            id = 465,
            questionText = "What is the traditional youth dormitory called among the Kharia tribe?",
            options = listOf("Giti-Ora", "Dhumkuria", "Kodi-Ghar", "Akhra"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Like the Mundas, the youth dormitory system for youth training among the Kharias is known as Giti-Ora."
        ),
        Question(
            id = 466,
            questionText = "What is the ancient metallurgical tribe of Jharkhand having its own archaic dialect called?",
            options = listOf("Asur", "Karmali", "Birhor", "Banjara"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "The Asur tribe is one of the oldest iron-smelting communities in the world; their ancient dialect is known as Asuri."
        ),
        Question(
            id = 467,
            questionText = "The language of the nomadic forest-dwelling 'Birhor' tribe belongs to which family?",
            options = listOf("Austro-Asiatic (Munda branch)", "Dravidian", "Indo-Aryan", "Tibetan"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Birhor (meaning 'man of the forest' in Mundari) speak a dialect belonging to the Austro-Asiatic Munda linguistic group."
        ),
        Question(
            id = 468,
            questionText = "Which script was invented for the Ho language by Bodra Lako in the 1940s-50s?",
            options = listOf("Warang Chiti", "Ol Chiki", "Tolong Siki", "Devanagari"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Lako Bodra conceived the Warang Chiti script to enable native literacy for the Ho language."
        ),
        Question(
            id = 469,
            questionText = "The 'Doklo Sohor' governance system is the customary tribal council of which community?",
            options = listOf("Kharia", "Ho", "Santhal", "Oraon"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "The traditional self-rule administrative assembly of the Kharia tribe is called the 'Doklo Sohor' system."
        ),
        Question(
            id = 470,
            questionText = "Which endangered language spoken in Palamu and Garhwa has been documented by UNESCO?",
            options = listOf("Asuri", "Khortha", "Bhojpuri", "Nagpuri"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Asuri, spoken by only a few thousand individuals of the Asur PVTG in Jharkhand, is categorized as critically endangered by UNESCO."
        )
    )
}
