package `in`.bitware.quiz4exam.data.levels.math

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 9: Speed, Distance, Trains & Boats
 */
object QuantMathLevel9 {
    const val TOPIC_EN = "Speed, Distance, Trains & Boats"
    const val TOPIC_HI = "चाल, समय, दूरी, रेलगाड़ी एवं नाव-धारा"

    val questions: List<Question> = listOf(
        Question(
            id = 581,
            questionText = "Convert a speed of 72 km/h into meters per second (m/s).",
            options = listOf("20 m/s", "25 m/s", "18 m/s", "15 m/s"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Multiply by 5/18: 72 × (5/18) = 4 × 5 = 20 m/s."
        ),
        Question(
            id = 582,
            questionText = "A train 150 meters long is running at 54 km/h. How many seconds will it take to pass a standing electric pole?",
            options = listOf("10 seconds", "12 seconds", "15 seconds", "8 seconds"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Speed = 54 × (5/18) = 15 m/s. Time = Distance / Speed = 150 / 15 = 10 seconds."
        ),
        Question(
            id = 583,
            questionText = "A man walks from his house to office at 4 km/h and returns at 6 km/h. What is his average speed for the whole journey?",
            options = listOf("4.8 km/h", "5.0 km/h", "4.5 km/h", "5.2 km/h"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Average speed for equal distance = 2xy / (x + y) = (2 × 4 × 6) / (4 + 6) = 48 / 10 = 4.8 km/h."
        ),
        Question(
            id = 584,
            questionText = "A train 240 meters long passes a platform 260 meters long in 25 seconds. What is the speed of the train in km/h?",
            options = listOf("72 km/h", "64 km/h", "80 km/h", "90 km/h"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Total distance = 240 + 260 = 500 m. Speed = 500 / 25 = 20 m/s. In km/h: 20 × (18/5) = 72 km/h."
        ),
        Question(
            id = 585,
            questionText = "A boat can travel with a speed of 13 km/h in still water. If the speed of the stream is 4 km/h, find the time taken by the boat to go 68 km downstream.",
            options = listOf("4 hours", "5 hours", "3.5 hours", "4.5 hours"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Downstream speed = 13 + 4 = 17 km/h. Time = 68 / 17 = 4 hours."
        ),
        Question(
            id = 586,
            questionText = "A man can row upstream at 8 km/h and downstream at 12 km/h. What is the speed of the man in still water?",
            options = listOf("10 km/h", "9 km/h", "11 km/h", "2 km/h"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Speed in still water = (Downstream + Upstream) / 2 = (12 + 8) / 2 = 10 km/h."
        ),
        Question(
            id = 587,
            questionText = "Two trains 140 m and 160 m long are running towards each other on parallel tracks at 60 km/h and 48 km/h. In how many seconds will they clear each other?",
            options = listOf("10 seconds", "12 seconds", "9 seconds", "15 seconds"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Relative speed = 60 + 48 = 108 km/h = 108 × 5/18 = 30 m/s. Total distance = 140 + 160 = 300 m. Time = 300 / 30 = 10 seconds."
        ),
        Question(
            id = 588,
            questionText = "Walking at 3/4 of his usual speed, a man reaches his office 20 minutes late. Find his usual time to cover the distance.",
            options = listOf("60 minutes", "45 minutes", "80 minutes", "75 minutes"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Time is inversely proportional to speed. Usual time = [Numerator / (Denominator - Numerator)] × Late time = [3 / (4 - 3)] × 20 = 60 minutes."
        ),
        Question(
            id = 589,
            questionText = "A thief is spotted by a policeman from a distance of 200 m. The thief runs at 10 km/h and the policeman runs at 11 km/h. What is the distance between them after 6 minutes?",
            options = listOf("100 m", "150 m", "120 m", "80 m"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Relative speed = 11 - 10 = 1 km/h = (1000 m / 60 min). In 6 minutes, policeman covers = (1000/60) × 6 = 100 m. Distance between them = 200 - 100 = 100 m."
        ),
        Question(
            id = 590,
            questionText = "A boat takes 90 minutes less to travel 36 miles downstream than to travel the same distance upstream. If the boat's speed in still water is 10 mph, find the speed of the stream.",
            options = listOf("2 mph", "3 mph", "4 mph", "2.5 mph"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "36/(10 - s) - 36/(10 + s) = 1.5. Testing s = 2: 36/8 - 36/12 = 4.5 - 3 = 1.5 hours. Speed of stream = 2 mph."
        )
    )
}
