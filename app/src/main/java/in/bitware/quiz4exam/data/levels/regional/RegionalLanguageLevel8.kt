package `in`.bitware.quiz4exam.data.levels.regional

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 8: Kurmali & Panchpargania Languages
 */
object RegionalLanguageLevel8 {
    const val TOPIC_EN = "Kurmali & Panchpargania Languages"
    const val TOPIC_HI = "कुरमाली एवं पंचपरगनिया भाषाएं"

    val questions: List<Question> = listOf(
        Question(
            id = 471,
            questionText = "'Kurmali' language is primarily associated with which farming community in Jharkhand?",
            options = listOf("Kudumi / Kurmi community", "Santhal", "Bedia", "Asur"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Kurmali is the traditional mother tongue of the Kudumi Mahto community spread across Ranchi, Ramgarh, Bokaro, and Singhbhum."
        ),
        Question(
            id = 472,
            questionText = "'Panchpargania' language derives its name from five historic parganas located in which modern district?",
            options = listOf(
                "Ranchi (Bundu, Tamar, Silli, Sonahatu, Baranda)",
                "Dhanbad",
                "Palamu",
                "Dumka"
            ),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Panchpargania is named after the 5 ancient parganas: Tamar, Bundu, Silli, Baranda, and Sonahatu in south-east Ranchi."
        ),
        Question(
            id = 473,
            questionText = "Who was the medieval Vaishnava poet of Panchpargania literature famous for Radha-Krishna songs?",
            options = listOf("Kavi Binand (Binandia)", "Ghasi Ram", "Beniram Mehta", "Srinivas Panuri"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Kavi Binand is revered as the greatest lyricist of Panchpargania, known for his poetic Bhakti lyrics."
        ),
        Question(
            id = 474,
            questionText = "Which script was historically used to record Kurmali folk songs on palm leaves?",
            options = listOf("Chis script / Kaithi", "Ol Chiki", "Warang Chiti", "Roman"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "The ancient Kurmali community used Kaithi and an indigenous script called Chis to write folk verses and herbal remedies."
        ),
        Question(
            id = 475,
            questionText = "'Tusu Parab' and its rhythmic folk songs are central to the culture of which language speakers?",
            options = listOf("Kurmali and Panchpargania", "Kurukh", "Malto", "Asuri"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Tusu Parab, celebrated on Makar Sankranti, is marked by unmarried girls carrying decorated Chourdals and singing Tusu geet in Kurmali/Panchpargania."
        ),
        Question(
            id = 476,
            questionText = "Who authored the acclaimed research book 'Kurmali Bhasha Tatva'?",
            options = listOf("Dr. Nand Kishore Singh", "Dr. H.N. Singh", "Dr. A.K. Jha", "Shishir Mahto"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Dr. Nand Kishore Singh published foundational grammatical and linguistic studies on the phonetics of Kurmali."
        ),
        Question(
            id = 477,
            questionText = "The traditional folk drama 'Chhau' of Tamar and Purulia relies heavily on songs written in:",
            options = listOf("Panchpargania and Kurmali", "Santhali", "Kurukh", "Kharia"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "The musical vocal accompaniments during classic Tamar-style Chhau dances are sung in the Panchpargania dialect."
        ),
        Question(
            id = 478,
            questionText = "'Java Geet' and 'Karam Geet' in Kurmali are traditionally sung exclusively by:",
            options = listOf("Unmarried young women (Kanyas)", "Village elders", "Only priests", "Warriors"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "During Karam festival, young maidens plant barley seeds in baskets (Java) and sing melodic Java songs for prosperity and fraternal long life."
        ),
        Question(
            id = 479,
            questionText = "In Panchpargania, the traditional wedding folk songs are termed:",
            options = listOf("Biyab Geet", "Dhumkuria Geet", "Hool Geet", "Chhata Geet"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "'Biyab Geet' are the customary ritualistic wedding melodies tracing every stage of the marriage ceremony in Panchpargania."
        ),
        Question(
            id = 480,
            questionText = "Which university in Jharkhand was the first to establish a dedicated 'Tribal and Regional Languages' (TRL) department?",
            options = listOf("Ranchi University", "Vinoba Bhave University", "Nilamber Pitamber University", "Kolhan University"),
            correctOptionIndex = 0,
            category = "Regional Language",
            explanation = "Ranchi University pioneered the Department of Tribal and Regional Languages in 1980 under the guidance of Dr. Ram Dayal Munda."
        )
    )
}
