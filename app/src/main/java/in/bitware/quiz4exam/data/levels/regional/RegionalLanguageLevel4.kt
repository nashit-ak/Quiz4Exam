package `in`.bitware.quiz4exam.data.levels.regional

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 4: Santhali Language & Ol Chiki
 */
object RegionalLanguageLevel4 {
    const val TOPIC_EN = "Santhali Language & Ol Chiki"
    const val TOPIC_HI = "संथाली भाषा एवं ओल चिकी"

    val questions: List<Question> = listOf(
        Question(
            id = 431,
            questionText = "In which year did Pandit Raghunath Murmu create the 'Ol Chiki' script?",
            options = listOf("1925", "1935", "1947", "1952"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Pandit Raghunath Murmu invented Ol Chiki in 1925 to give the Santhali language its own phonetic writing system."
        ),
        Question(
            id = 432,
            questionText = "How many letters/characters are there in the standard Ol Chiki alphabet?",
            options = listOf("30", "35", "42", "48"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "The Ol Chiki alphabet comprises 30 letters arranged in 6 rows of 5 characters each."
        ),
        Question(
            id = 433,
            questionText = "Which Norwegian missionary made monumental contributions to Santhali folk literature and dictionary?",
            options = listOf("Paul Olaf Bodding (P.O. Bodding)", "Lars Olsen Skrefsrud", "Father Hoffmann", "William Carey"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "P.O. Bodding compiled the authoritative 5-volume 'Santal Dictionary' and documented Santhali folklore and indigenous medicine."
        ),
        Question(
            id = 434,
            questionText = "What is the traditional village priest called in Santhali culture?",
            options = listOf("Naike", "Pahan", "Deori", "Manjhi"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "In a Santhal village, the sacred religious rituals and sacrifices are officiated by the village priest known as the Naike."
        ),
        Question(
            id = 435,
            questionText = "Who was the first Santhali writer to receive the Padma Shri award (in 2021)?",
            options = listOf("Chutni Mahato", "Damayanti Besra", "Sukumar Tudu", "Jadumani Besra"),
            correctOptionIndex = 1,
            category = "Regional Language",
            explanation = "Dr. Damayanti Besra was awarded the Padma Shri for her outstanding literary contributions to Santhali poetry and education."
        ),
        Question(
            id = 436,
            questionText = "The traditional creation myth and ancient songs of the Santhals are known as:",
            options = listOf("Binti", "Hool Geet", "Karam Binti", "Bakhrhor"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "'Binti' is the traditional liturgical song sung during Santhal marriage ceremonies narrating the creation of mankind and earth."
        ),
        Question(
            id = 437,
            questionText = "Which premier Santhali newspaper was started in 1947 by Pandit Raghunath Murmu?",
            options = listOf("Sagen Sakam", "Hor Sambad", "Pahar", "Disom Baba"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Pandit Raghunath Murmu established the monthly journal 'Sagen Sakam' to spread literacy in the Ol Chiki script."
        ),
        Question(
            id = 438,
            questionText = "'Hor Sambad', the long-running government-backed Santhali magazine, was published from which town?",
            options = listOf("Dumka", "Deoghar", "Ranchi", "Baripada"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "'Hor Sambad' was launched in 1947 from Dumka in Santhal Pargana to communicate news and literature in Santhali."
        ),
        Question(
            id = 439,
            questionText = "In Santhali village administration, the head of the village council is titled:",
            options = listOf("Manjhi Haram", "Paranik", "Godet", "Jog Manjhi"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "The traditional secular village headman in the Manjhi Pargana system is called the Manjhi Haram."
        ),
        Question(
            id = 440,
            questionText = "Which Santhali literary drama by Pandit Raghunath Murmu is considered a timeless masterpiece?",
            options = listOf("Bidu Chandan", "Kherwal Bir", "Darege Dhan", "Hul Garam"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "'Bidu Chandan' is an iconic romantic-moral play written by Raghunath Murmu depicting legendary Santhal lore."
        )
    )
}
