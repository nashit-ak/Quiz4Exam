package `in`.bitware.quiz4exam.data.levels.regional

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 10: Mixed Revision & Advanced Regional Studies
 */
object RegionalLanguageLevel10 {
    const val TOPIC_EN = "Mixed Revision & Advanced Regional Studies"
    const val TOPIC_HI = "मिश्रित पुनरावृत्ति एवं उन्नत क्षेत्रीय अध्ययन"

    val questions: List<Question> = listOf(
        Question(
            id = 491,
            questionText = "How many regional and tribal languages have been accorded the status of 'Second Official Language' in Jharkhand?",
            options = listOf("16", "12", "14", "18"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Jharkhand has officially notified 16 languages as second official languages, including Santhali, Mundari, Kurukh, Ho, Kharia, Khortha, Nagpuri, Kurmali, etc."
        ),
        Question(
            id = 492,
            questionText = "Which university in Ranchi houses the Dr. Ram Dayal Munda Tribal Welfare Research Institute (TRI)?",
            options = listOf("Morabadi Campus, Ranchi", "Hazaribagh", "Dhanbad", "Chaibasa"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "The landmark Tribal Research Institute (TRI), dedicated to tribal ethnography and linguistics, is situated at Morabadi in Ranchi."
        ),
        Question(
            id = 493,
            questionText = "In the Mundari language, what does the suffix '-da' in river names (like Damodar, Subarnarekha's older forms) signify?",
            options = listOf("Water / River", "Mountain", "Forest", "Rock"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "In Austro-Asiatic Munda linguistics, 'Da' or 'Dah' stands for water, reflected in waterbodies like Karkari-da, Gara-da, etc."
        ),
        Question(
            id = 494,
            questionText = "Who wrote the famous Santhali book of moral maxims titled 'Darege Dhan'?",
            options = listOf("Pandit Raghunath Murmu", "Sadhu Ramchand Murmu", "Gora Chand Tudu", "Bhogla Soren"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "'Darege Dhan' (Tree is Wealth) and philosophical literature were penned by Pandit Raghunath Murmu to promote nature stewardship."
        ),
        Question(
            id = 495,
            questionText = "The tribal ritual of 'Baha Parab' among the Santhals and Hos celebrates which blossom?",
            options = listOf("Sal flower (Saal Sarjom)", "Lotus", "Mahua", "Palash"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "'Baha' means flower in Austro-Asiatic tongues; Baha Parab celebrates the spring blooming of the sacred Sal and Mahua trees."
        ),
        Question(
            id = 496,
            questionText = "Who wrote the famous historical play 'Mahabali Radhe Kar Balidan' in Nagpuri?",
            options = listOf("Dr. Girdhari Ram Gonjhu", "Dr. Shravan Kumar Goswami", "Praful Kumar Rai", "Ghasi Ram"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Eminent scholar and Padma Shri recipient Dr. Girdhari Ram Gonjhu authored the celebrated Nagpuri drama 'Mahabali Radhe Kar Balidan'."
        ),
        Question(
            id = 497,
            questionText = "In the traditional Santhal legal system, what is the highest appellate court of the entire community called?",
            options = listOf("Lo Bir Baisi", "Manjhi Baisi", "Pargana Baisi", "Dhumkuria"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "'Lo Bir Baisi' (the Forest Council) is the supreme judicial authority in Santhal customary law, convened during the annual Sendra hunt."
        ),
        Question(
            id = 498,
            questionText = "'Giti-Ora' in Munda and Kharia villages traditionally serves what primary educational purpose?",
            options = listOf(
                "Transmitting oral history, folklore, music, and community morals",
                "Only archery training",
                "Formal script learning",
                "Farming lessons only"
            ),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Giti-Ora served as an indigenous social learning hub where village elders passed on genealogy, riddles, moral values, and music."
        ),
        Question(
            id = 499,
            questionText = "The 'Panchpargania' language shows phonetic lexical influence from which major neighboring language?",
            options = listOf("Bengali and Odia", "Maithili", "Marathi", "Gujarati"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Because of geographic proximity to West Bengal and Mayurbhanj (Odisha), Panchpargania displays rich phonetic blending with Bengali and Odia."
        ),
        Question(
            id = 500,
            questionText = "Which historical battle or hero is celebrated in traditional 'Chod-Khortha' heroic ballads?",
            options = listOf(
                "Tikait Umrao Singh, Sheikh Bhikhari & local freedom warriors",
                "Raja Man Singh",
                "Aurangzeb",
                "Robert Clive"
            ),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Chod-Khortha and Veer-Ras folk poetry celebrate regional 1857 martyrs like Tikait Umrao Singh, Sheikh Bhikhari, and local freedom fighters."
        )
    )
}
