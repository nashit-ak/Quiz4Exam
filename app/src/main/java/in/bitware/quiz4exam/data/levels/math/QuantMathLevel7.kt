package `in`.bitware.quiz4exam.data.levels.math

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 7: Simple & Compound Interest
 */
object QuantMathLevel7 {
    const val TOPIC_EN = "Simple & Compound Interest"
    const val TOPIC_HI = "साधारण एवं चक्रवृद्धि ब्याज"

    val questions: List<Question> = listOf(
        Question(
            id = 561,
            questionText = "At what rate of simple interest per annum will a sum of money double itself in 8 years?",
            options = listOf("12.5%", "10%", "15%", "8%"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "For doubling, SI = P. R = (SI × 100) / (P × T) = (P × 100) / (P × 8) = 100 / 8 = 12.5%."
        ),
        Question(
            id = 562,
            questionText = "Find the compound interest on ₹10,000 for 2 years at 10% per annum compounded annually.",
            options = listOf("₹2,100", "₹2,000", "₹2,200", "₹2,050"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Amount = 10,000 × (1.10)² = 10,000 × 1.21 = ₹12,100. CI = 12,100 - 10,000 = ₹2,100."
        ),
        Question(
            id = 563,
            questionText = "The difference between simple interest and compound interest on a sum of money for 2 years at 5% per annum is ₹15. Find the sum.",
            options = listOf("₹6,000", "₹5,000", "₹4,500", "₹7,500"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Difference for 2 years = P × (R / 100)². 15 = P × (5/100)² = P × (1/400) => P = 15 × 400 = ₹6,000."
        ),
        Question(
            id = 564,
            questionText = "A sum of money at compound interest amounts to thrice of itself in 3 years. In how many years will it become 9 times of itself?",
            options = listOf("6 years", "9 years", "8 years", "12 years"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "If a sum becomes 3¹ times in 3 years, it becomes 9 times (3²) in 2 × 3 = 6 years."
        ),
        Question(
            id = 565,
            questionText = "What principal will yield ₹120 as simple interest at 6% per annum in 5 years?",
            options = listOf("₹400", "₹500", "₹600", "₹450"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "P = (SI × 100) / (R × T) = (120 × 100) / (6 × 5) = 12000 / 30 = ₹400."
        ),
        Question(
            id = 566,
            questionText = "A sum invested at simple interest amounts to ₹756 in 2 years and to ₹873 in 3.5 years. Find the sum.",
            options = listOf("₹600", "₹620", "₹580", "₹650"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "SI for 1.5 years = 873 - 756 = ₹117. SI for 1 year = 117 / 1.5 = ₹78. SI for 2 years = 78 × 2 = ₹156. Sum = 756 - 156 = ₹600."
        ),
        Question(
            id = 567,
            questionText = "If the interest is compounded half-yearly, what will be the compound interest on ₹5,000 at 8% per annum for 1 year?",
            options = listOf("₹408", "₹400", "₹416", "₹412"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Rate = 8/2 = 4% per half year, Time = 2 periods. CI = 5000 × [(1.04)² - 1] = 5000 × [1.0816 - 1] = 5000 × 0.0816 = ₹408."
        ),
        Question(
            id = 568,
            questionText = "A sum of money doubles itself in 5 years at simple interest. In how many years will it become 4 times of itself?",
            options = listOf("15 years", "20 years", "10 years", "12 years"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "(N1 - 1)/T1 = (N2 - 1)/T2 => (2 - 1)/5 = (4 - 1)/T2 => 1/5 = 3/T2 => T2 = 15 years."
        ),
        Question(
            id = 569,
            questionText = "Find the effective annual rate of interest corresponding to a nominal rate of 6% per annum compounded half-yearly.",
            options = listOf("6.09%", "6.12%", "6.05%", "6.18%"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Effective rate = (1 + 0.03)² - 1 = 1.0609 - 1 = 0.0609 or 6.09%."
        ),
        Question(
            id = 570,
            questionText = "A sum of ₹1,600 gives a simple interest of ₹252 in 2 years and 3 months. Find the annual rate of interest.",
            options = listOf("7%", "6.5%", "7.5%", "8%"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Time = 2 + (3/12) = 2.25 years. Rate = (252 × 100) / (1600 × 2.25) = 25200 / 3600 = 7%."
        )
    )
}
