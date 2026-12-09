package `in`.bitware.quiz4exam.data.levels.math

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 8: Time, Work, Pipes & Cisterns
 */
object QuantMathLevel8 {
    const val TOPIC_EN = "Time, Work, Pipes & Cisterns"
    const val TOPIC_HI = "समय, कार्य, नल एवं टंकी"

    val questions: List<Question> = listOf(
        Question(
            id = 571,
            questionText = "A can finish a work in 12 days and B can finish it in 18 days. In how many days can they complete it working together?",
            options = listOf("7.2 days", "8 days", "6 days", "7.5 days"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "(A × B) / (A + B) = (12 × 18) / (12 + 18) = 216 / 30 = 7.2 days."
        ),
        Question(
            id = 572,
            questionText = "A is twice as good a workman as B, and together they complete a piece of work in 14 days. In how many days can A alone finish the work?",
            options = listOf("21 days", "28 days", "18 days", "24 days"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Ratio of efficiency A : B = 2 : 1. Total work = (2 + 1) × 14 = 42 units. Time taken by A alone = 42 / 2 = 21 days."
        ),
        Question(
            id = 573,
            questionText = "12 men can complete a project in 16 days. How many men are required to finish the same work in 24 days?",
            options = listOf("8 men", "10 men", "6 men", "9 men"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "M1 × D1 = M2 × D2 => 12 × 16 = M2 × 24 => M2 = 192 / 24 = 8 men."
        ),
        Question(
            id = 574,
            questionText = "A and B can do a work in 10 days and 15 days respectively. They worked together for 3 days and then A left. In how many more days will B finish the remaining work?",
            options = listOf("7.5 days", "6 days", "8 days", "9 days"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Total work (LCM) = 30 units. A's efficiency = 3 units/day, B's = 2 units/day. Work in 3 days = 3 × (3 + 2) = 15 units. Remaining = 15 units. Time for B = 15 / 2 = 7.5 days."
        ),
        Question(
            id = 575,
            questionText = "Pipe A can fill a tank in 6 hours and Pipe B can empty it in 8 hours. If both pipes are opened together, in how many hours will the tank be full?",
            options = listOf("24 hours", "18 hours", "12 hours", "14 hours"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Net filling rate per hour = 1/6 - 1/8 = (4 - 3)/24 = 1/24. Time required = 24 hours."
        ),
        Question(
            id = 576,
            questionText = "Three pipes A, B, and C can fill a reservoir in 10, 12, and 15 hours respectively. How long will they take to fill it together?",
            options = listOf("4 hours", "5 hours", "3.5 hours", "6 hours"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "LCM of (10, 12, 15) = 60 units. Efficiency of A = 6, B = 5, C = 4. Combined efficiency = 15 units/hr. Time = 60 / 15 = 4 hours."
        ),
        Question(
            id = 577,
            questionText = "If 4 men or 6 women can reap a field in 50 days, in how many days can 2 men and 3 women reap the same field?",
            options = listOf("50 days", "40 days", "60 days", "45 days"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "4 Men = 6 Women => 2 Men = 3 Women. Thus, 2 Men + 3 Women = 3 Women + 3 Women = 6 Women. Since 6 women take 50 days, the answer is 50 days."
        ),
        Question(
            id = 578,
            questionText = "A can do a piece of work in 20 days. After working for 5 days, he is assisted by B and they complete the remaining work in 9 days. How long will B alone take to do the whole work?",
            options = listOf("30 days", "36 days", "40 days", "45 days"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "A does 5/20 = 1/4 of work. Remaining 3/4 work is finished by (A + B) in 9 days, meaning (A + B) can finish full work in 9 × 4/3 = 12 days. B alone = 1/12 - 1/20 = (5 - 3)/60 = 2/60 = 1/30. So B alone takes 30 days."
        ),
        Question(
            id = 579,
            questionText = "A cistern has a leak which empties it in 8 hours. A tap is turned on which admits 6 liters a minute into the cistern, and it is now emptied in 12 hours. Find capacity of the cistern.",
            options = listOf("8,640 liters", "7,200 liters", "9,600 liters", "6,400 liters"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Inlet tap rate = 1/8 - 1/12 = 1/24 tank per hour. Time to fill empty cistern = 24 hours = 24 × 60 = 1,440 minutes. Capacity = 1,440 × 6 liters = 8,640 liters."
        ),
        Question(
            id = 580,
            questionText = "A contract is to be completed in 46 days and 117 men were set to work, each working 8 hours a day. After 33 days, 4/7 of the work is completed. How many additional men are required to finish on time working 9 hours a day?",
            options = listOf("81 men", "98 men", "65 men", "72 men"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Remaining days = 46 - 33 = 13 days. Remaining work = 3/7. Formula: (M1 × D1 × H1) / W1 = (M2 × D2 × H2) / W2. (117 × 33 × 8) / 4 = (M2 × 13 × 9) / 3 => M2 = 198 men. Additional men required = 198 - 117 = 81 men."
        )
    )
}
