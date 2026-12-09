package `in`.bitware.quiz4exam.data.levels.math

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 2: Simplification, Fractions & Surds
 */
object QuantMathLevel2 {
    const val TOPIC_EN = "Simplification, Fractions & Surds"
    const val TOPIC_HI = "सरलीकरण, भिन्न एवं करणी"

    val questions: List<Question> = listOf(
        Question(
            id = 511,
            questionText = "Evaluate: 25 - [16 - {12 - (8 - 4)}].",
            options = listOf("17", "15", "19", "21"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Step 1: 8 - 4 = 4. Step 2: 12 - 4 = 8. Step 3: 16 - 8 = 8. Step 4: 25 - 8 = 17."
        ),
        Question(
            id = 512,
            questionText = "What is the square root of 0.000144?",
            options = listOf("0.012", "0.0012", "0.12", "0.00012"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "√144 = 12. Since there are 6 decimal places under the square root, the result will have 6 / 2 = 3 decimal places: 0.012."
        ),
        Question(
            id = 513,
            questionText = "Evaluate: (0.7 × 0.7 × 0.7 + 0.3 × 0.3 × 0.3) / (0.7 × 0.7 - 0.7 × 0.3 + 0.3 × 0.3).",
            options = listOf("1", "0.4", "0.21", "0.7"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Using the identity (a³ + b³) / (a² - ab + b²) = (a + b). Here a = 0.7 and b = 0.3, so 0.7 + 0.3 = 1."
        ),
        Question(
            id = 514,
            questionText = "If √x / 16 = 0.04, then what is the value of x?",
            options = listOf("0.4096", "0.64", "0.064", "4.096"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "√x = 16 × 0.04 = 0.64. Squaring both sides: x = (0.64)² = 0.4096."
        ),
        Question(
            id = 515,
            questionText = "Simplify: (81)^(3/4).",
            options = listOf("27", "9", "81", "243"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "81 = 3⁴. So (3⁴)^(3/4) = 3^(4 × 3/4) = 3³ = 27."
        ),
        Question(
            id = 516,
            questionText = "Find the value of: √72 + √72 + √72 + ... up to infinity.",
            options = listOf("8", "9", "7", "6"),
            correctOptionIndex = 1,
            category = "Quantitative Aptitude",
            explanation = "For √(n + √(n + ...)), factor 72 into two consecutive integers: 8 × 9. For addition (+), the answer is the larger factor = 9."
        ),
        Question(
            id = 517,
            questionText = "Which of the following fractions is the largest?",
            options = listOf("7/8", "5/6", "6/7", "4/5"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "All fractions have a difference of 1 between numerator and denominator. When the difference is equal, the fraction with the largest numerator is the greatest: 7/8 = 0.875."
        ),
        Question(
            id = 518,
            questionText = "Evaluate: 48 ÷ 12 × (9/8 of 4/3) ÷ (3/4 of 2/3).",
            options = listOf("12", "16", "8", "10"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "9/8 of 4/3 = 3/2. 3/4 of 2/3 = 1/2. Now: 48 ÷ 12 × (3/2) ÷ (1/2) = 4 × (3/2) × 2 = 12."
        ),
        Question(
            id = 519,
            questionText = "If a/b = 4/5 and b/c = 15/16, what is the value of (c² - a²) / (c² + a²)?",
            options = listOf("7/25", "1/7", "3/4", "9/16"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "a/c = (a/b) × (b/c) = (4/5) × (15/16) = 3/4. Let a = 3, c = 4. (4² - 3²) / (4² + 3²) = (16 - 9) / (16 + 9) = 7/25."
        ),
        Question(
            id = 520,
            questionText = "The value of (2.3)³ - (0.027) / [(2.3)² + 0.69 + 0.09] is:",
            options = listOf("2.0", "2.6", "1.7", "2.3"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Identity (a³ - b³) / (a² + ab + b²) = a - b. Here a = 2.3 and b = 0.3. Result = 2.3 - 0.3 = 2.0."
        )
    )
}
