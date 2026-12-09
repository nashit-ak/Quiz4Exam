package `in`.bitware.quiz4exam.data.levels.math

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 5: Ratio, Proportion & Partnership
 */
object QuantMathLevel5 {
    const val TOPIC_EN = "Ratio, Proportion & Partnership"
    const val TOPIC_HI = "अनुपात, समानुपात एवं साझेदारी"

    val questions: List<Question> = listOf(
        Question(
            id = 541,
            questionText = "If A : B = 2 : 3 and B : C = 4 : 5, find the continuous ratio A : B : C.",
            options = listOf("8 : 12 : 15", "6 : 9 : 15", "8 : 10 : 15", "2 : 4 : 5"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "A : B = 8 : 12 (multiplying by 4), B : C = 12 : 15 (multiplying by 3). Thus, A : B : C = 8 : 12 : 15."
        ),
        Question(
            id = 542,
            questionText = "Divide ₹1,050 among A, B, and C in the ratio 2 : 3 : 5. What is the share of B?",
            options = listOf("₹315", "₹210", "₹525", "₹300"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Total ratio parts = 2 + 3 + 5 = 10 parts. 1 part = 1050 / 10 = ₹105. B's share = 3 × 105 = ₹315."
        ),
        Question(
            id = 543,
            questionText = "What is the third proportional to 9 and 12?",
            options = listOf("16", "15", "18", "21"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Third proportional c = b² / a = 12² / 9 = 144 / 9 = 16."
        ),
        Question(
            id = 544,
            questionText = "Find the mean proportional between 4 and 64.",
            options = listOf("16", "12", "20", "24"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Mean proportional = √(a × b) = √(4 × 64) = √256 = 16."
        ),
        Question(
            id = 545,
            questionText = "The ratio of two numbers is 3 : 4. If 8 is added to each number, the ratio becomes 4 : 5. Find the numbers.",
            options = listOf("24 and 32", "18 and 24", "12 and 16", "27 and 36"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "(3x + 8) / (4x + 8) = 4 / 5 => 5(3x + 8) = 4(4x + 8) => 15x + 40 = 16x + 32 => x = 8. Numbers are 3(8) = 24 and 4(8) = 32."
        ),
        Question(
            id = 546,
            questionText = "A bag contains ₹1, 50 paise, and 25 paise coins in the ratio 5 : 6 : 8 amounting to ₹200. How many 50 paise coins are there?",
            options = listOf("120", "100", "80", "150"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Value ratio = 5(1) + 6(0.50) + 8(0.25) = 5 + 3 + 2 = 10 units. 10 units = ₹200 => 1 unit = 20. Number of 50p coins = 6 × 20 = 120."
        ),
        Question(
            id = 547,
            questionText = "A and B start a business investing ₹20,000 and ₹30,000 respectively. At the end of the year, total profit is ₹15,000. What is A's share?",
            options = listOf("₹6,000", "₹9,000", "₹7,500", "₹5,000"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Investment ratio = 20,000 : 30,000 = 2 : 3. Total parts = 5. A's profit = (2/5) × 15,000 = ₹6,000."
        ),
        Question(
            id = 548,
            questionText = "A invested ₹10,000 for 12 months and B invested ₹15,000 for 8 months. What is the ratio of their profit sharing?",
            options = listOf("1 : 1", "2 : 3", "3 : 2", "4 : 3"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Profit ratio = (10,000 × 12) : (15,000 × 8) = 120,000 : 120,000 = 1 : 1."
        ),
        Question(
            id = 549,
            questionText = "The incomes of A and B are in the ratio 5 : 4 and their expenditures are in the ratio 3 : 2. If each saves ₹1,600, find A's income.",
            options = listOf("₹4,000", "₹3,200", "₹5,000", "₹4,800"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "(5x - 1600) / (4x - 1600) = 3 / 2 => 10x - 3200 = 12x - 4800 => 2x = 1600 => x = 800. A's income = 5 × 800 = ₹4,000."
        ),
        Question(
            id = 550,
            questionText = "If x : y = 3 : 4, what is the value of (5x + 2y) : (7x - y)?",
            options = listOf("23 : 17", "21 : 19", "19 : 17", "23 : 15"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Substitute x = 3, y = 4: [5(3) + 2(4)] / [7(3) - 4] = (15 + 8) / (21 - 4) = 23 / 17."
        )
    )
}
