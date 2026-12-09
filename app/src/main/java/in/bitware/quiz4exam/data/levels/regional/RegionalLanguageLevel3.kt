package `in`.bitware.quiz4exam.data.levels.regional

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 3: Nagpuri (Sadri) Language & Folklore
 */
object RegionalLanguageLevel3 {
    const val TOPIC_EN = "Nagpuri (Sadri) Language & Folklore"
    const val TOPIC_HI = "नागपुरी (सादरी) भाषा एवं लोक-संस्कृति"

    val questions: List<Question> = listOf(
        Question(
            id = 421,
            questionText = "Nagpuri language is primarily spoken in which administrative division of Jharkhand?",
            options = listOf("South Chotanagpur & Palamu", "Santhal Pargana", "Kolhan", "North Chotanagpur"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Nagpuri (Sadri) is the dominant regional lingua franca of South Chotanagpur (Ranchi, Gumla, Simdega, Lohardaga) and parts of Palamu."
        ),
        Question(
            id = 422,
            questionText = "Nagpuri was historically the official court language of which royal dynasty?",
            options = listOf("Nagvanshi Dynasty", "Chero Dynasty", "Singh Dynasty", "Ramgarh Raj"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Nagpuri served as the court language and literary medium under the Nagvanshi rulers of Chotanagpur for centuries."
        ),
        Question(
            id = 423,
            questionText = "Who is regarded as the first poet (Aadi Kavi) of Nagpuri literature?",
            options = listOf("Raghunath Shah (Raghunath Nripati)", "Beniram Mehta", "Ghasi Ram", "Hanuman Singh"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "The 50th Nagvanshi king, Maharaja Raghunath Shah (17th century), is considered the first known lyricist and Aadi Kavi of Nagpuri."
        ),
        Question(
            id = 424,
            questionText = "Who was the court poet who composed the legendary Nagpuri work 'Nagvanshavali'?",
            options = listOf("Beniram Mehta", "Ghasi Ram", "Kaviraj Dripal", "Maharaj Durjan Sal"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Beniram Mehta composed 'Nagvanshavali' in 1876, chronicling the dynastic history of the Nagvanshi kings."
        ),
        Question(
            id = 425,
            questionText = "Which traditional wedding dance and musical form is exclusively popular in Nagpuri culture?",
            options = listOf("Domkach", "Chhau", "Paika", "Natua"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Domkach is performed by women at home during wedding nights while the bridegroom's procession (Barat) is away."
        ),
        Question(
            id = 426,
            questionText = "Who wrote the first formal grammar book of the Nagpuri language in 1896?",
            options = listOf("Father E.H. Whitley", "Rev. P.O. Bodding", "Father John Baptist Hoffmann", "Sir George Grierson"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Father E.H. Whitley published 'Notes on the Ganwari Dialect of Lohardaga, Chota Nagpur' in 1896, the first grammar of Nagpuri."
        ),
        Question(
            id = 427,
            questionText = "'Jhumair' in Nagpuri folk music is classified based on performance timing into:",
            options = listOf(
                "Janani Jhumair & Mardana Jhumair",
                "Bhadriya & Aashadhi",
                "Rasiya & Birha",
                "Borgeet & Bhatiali"
            ),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Nagpuri Jhumair is divided into Janani (female), Mardana (male), and seasonal variations like Angnai and Pawas."
        ),
        Question(
            id = 428,
            questionText = "'Karam Geet' in Nagpuri is performed during which Hindu lunar month?",
            options = listOf("Bhadrapada (Bhado)", "Chaitra", "Kartik", "Ashwin"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Karam festival and its devotional folk songs take place on the Ekadashi of the waxing moon (Shukla Paksha) in Bhadrapada."
        ),
        Question(
            id = 429,
            questionText = "Who is honored as the 'Vidyapati of Nagpuri'?",
            options = listOf("Ghasi Ram", "Naimuddin Mirdaha", "Dr. B.P. Keshri", "Sharda Prasad Sharma"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Ghasi Ram composed extensive Krishna-bhakti poems and geets in Nagpuri, earning him comparisons to Maithili poet Vidyapati."
        ),
        Question(
            id = 430,
            questionText = "The research organisation 'Jharkhandi Bhasha Sahitya Sanskriti Akhra' was founded by:",
            options = listOf("Dr. B.P. Keshri", "Ram Dayal Munda", "Dr. Nirmal Minz", "Bandhu Tirkey"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Dr. Bisheshwar Prasad Keshri was a pioneer who institutionalized Nagpuri literary studies and folk culture research."
        )
    )
}
