package `in`.bitware.quiz4exam.data.levels.math

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 3: Percentage & Its Applications
 */
object QuantMathLevel3 {
    const val TOPIC_EN = "Percentage & Its Applications"
    const val TOPIC_HI = "प्रतिशतता एवं उसके अनुप्रयोग"

    val questions: List<Question> = listOf(
        Question(
            id = 521,
            questionText = "If the price of sugar increases by 25%, by what percentage must a family reduce its consumption to keep expenditure unchanged?",
            options = listOf("20%", "25%", "16.67%", "15%"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Reduction % = [R / (100 + R)] × 100 = [25 / 125] × 100 = 20%."
        ),
        Question(
            id = 522,
            questionText = "A student scored 36% marks and failed by 24 marks. Another student scored 45% marks and obtained 12 marks more than passing marks. Find the maximum marks.",
            options = listOf("400", "450", "500", "350"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Difference in % = 45% - 36% = 9%. Difference in marks = 24 + 12 = 36. 9% = 36 marks => 100% = (36/9) × 100 = 400 marks."
        ),
        Question(
            id = 523,
            questionText = "If A's salary is 20% more than B's salary, then B's salary is how much percent less than A's salary?",
            options = listOf("16.67%", "20%", "25%", "15%"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Less % = [20 / (100 + 20)] × 100 = (20 / 120) × 100 = 100 / 6 = 16.67% (or 16 2/3%)."
        ),
        Question(
            id = 524,
            questionText = "In an election between two candidates, the winner got 58% of valid votes and won by a majority of 3,200 votes. Find the total number of valid votes.",
            options = listOf("20,000", "25,000", "18,000", "16,000"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Winner = 58%, Loser = 42%. Margin = 58% - 42% = 16%. Total votes = (3200 / 16) × 100 = 20,000."
        ),
        Question(
            id = 525,
            questionText = "The population of a town increases by 10% annually. If the present population is 44,000, what will it be after 2 years?",
            options = listOf("53,240", "52,800", "50,000", "54,200"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Population = 44,000 × (1.10)² = 44,000 × 1.21 = 53,240."
        ),
        Question(
            id = 526,
            questionText = "15% of 60% of a number is 36. What is the number?",
            options = listOf("400", "300", "500", "450"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "(15/100) × (60/100) × x = 36 => 0.09x = 36 => x = 36 / 0.09 = 400."
        ),
        Question(
            id = 527,
            questionText = "A man spends 75% of his income. If his income increases by 20% and expenditure increases by 10%, what is the percentage increase in his savings?",
            options = listOf("50%", "40%", "30%", "25%"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Let Income = 100, Exp = 75, Savings = 25. New Income = 120. New Exp = 75 × 1.10 = 82.5. New Savings = 120 - 82.5 = 37.5. Increase in savings = [(37.5 - 25) / 25] × 100 = (12.5 / 25) × 100 = 50%."
        ),
        Question(
            id = 528,
            questionText = "When 40 is subtracted from 40% of a number, the result is 40. Find the number.",
            options = listOf("200", "160", "240", "100"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "0.40x - 40 = 40 => 0.40x = 80 => x = 80 / 0.40 = 200."
        ),
        Question(
            id = 529,
            questionText = "In an examination, 70% candidates passed in English and 80% passed in Mathematics, while 10% failed in both. If 144 candidates passed in both, find total candidates.",
            options = listOf("240", "200", "300", "280"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Failed in English = 30%, Failed in Math = 20%, Failed in both = 10%. Total failed = 30 + 20 - 10 = 40%. Passed in both = 100 - 40 = 60%. Total = (144 / 60) × 100 = 240."
        ),
        Question(
            id = 530,
            questionText = "If the radius of a circle is increased by 20%, by what percentage does its area increase?",
            options = listOf("44%", "40%", "20%", "48%"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Net change = x + y + (xy / 100) = 20 + 20 + (20 × 20 / 100) = 44%."
        )
    )
}
