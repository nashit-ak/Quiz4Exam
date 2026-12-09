package `in`.bitware.quiz4exam.data.levels.math

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 4: Profit, Loss & Discount
 */
object QuantMathLevel4 {
    const val TOPIC_EN = "Profit, Loss & Discount"
    const val TOPIC_HI = "लाभ, हानि एवं छूट (बट्टा)"

    val questions: List<Question> = listOf(
        Question(
            id = 531,
            questionText = "An article bought for ₹450 was sold for ₹540. What is the profit percentage?",
            options = listOf("20%", "18%", "25%", "15%"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Profit = 540 - 450 = ₹90. Profit % = (90 / 450) × 100 = 20%."
        ),
        Question(
            id = 532,
            questionText = "By selling an article for ₹720, a shopkeeper loses 10%. At what price should he sell it to gain 15%?",
            options = listOf("₹920", "₹900", "₹880", "₹940"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "CP = 720 / 0.90 = ₹800. For 15% gain, SP = 800 × 1.15 = ₹920."
        ),
        Question(
            id = 533,
            questionText = "The cost price of 15 articles is equal to the selling price of 12 articles. What is the profit percentage?",
            options = listOf("25%", "20%", "30%", "15%"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "15 CP = 12 SP => SP/CP = 15/12 = 5/4. Profit % = [(5 - 4) / 4] × 100 = 25%."
        ),
        Question(
            id = 534,
            questionText = "A dishonest dealer claims to sell goods at cost price but uses a weight of 900 grams for a 1 kg weight. Find his gain percentage.",
            options = listOf("11.11%", "10%", "12.5%", "9.09%"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Gain % = [Error / (True Value - Error)] × 100 = [100 / 900] × 100 = 11.11% (or 11 1/9%)."
        ),
        Question(
            id = 535,
            questionText = "Find the single discount equivalent to two successive discounts of 20% and 10%.",
            options = listOf("28%", "30%", "26%", "25%"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Equivalent Discount = D1 + D2 - (D1 × D2 / 100) = 20 + 10 - (200 / 100) = 28%."
        ),
        Question(
            id = 536,
            questionText = "A trader marks his goods 30% above the cost price and allows a discount of 15%. What is his net profit percentage?",
            options = listOf("10.5%", "12%", "15%", "9.5%"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Let CP = 100. Marked Price = 130. SP = 130 × (1 - 0.15) = 130 × 0.85 = 110.5. Profit = 110.5 - 100 = 10.5%."
        ),
        Question(
            id = 537,
            questionText = "If an article is sold at a gain of 5% instead of a loss of 5%, a seller gets ₹60 more. What is the cost price?",
            options = listOf("₹600", "₹500", "₹700", "₹650"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Difference = 5% - (-5%) = 10%. 10% of CP = ₹60 => CP = 60 × 10 = ₹600."
        ),
        Question(
            id = 538,
            questionText = "A person sells two chairs for ₹1,200 each. On one he gains 20% and on the other he loses 20%. What is his overall gain or loss percentage?",
            options = listOf("4% loss", "4% gain", "No profit no loss", "2% loss"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "When two items are sold at the same price with equal profit and loss %, there is always a loss: Loss % = (x / 10)² = (20 / 10)² = 4% loss."
        ),
        Question(
            id = 539,
            questionText = "A discount of 16% on the marked price of a book enables a man to buy a pen worth ₹80 for free. What is the marked price of the book?",
            options = listOf("₹500", "₹480", "₹600", "₹400"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "16% of Marked Price = ₹80 => Marked Price = (80 / 16) × 100 = ₹500."
        ),
        Question(
            id = 540,
            questionText = "By selling 33 meters of cloth, a shopkeeper gains the selling price of 11 meters. Find the profit percentage.",
            options = listOf("50%", "33.33%", "25%", "40%"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Profit = 11 SP = 33 SP - 33 CP => 33 CP = 22 SP => SP/CP = 33/22 = 3/2. Profit % = [(3 - 2) / 2] × 100 = 50%."
        )
    )
}
