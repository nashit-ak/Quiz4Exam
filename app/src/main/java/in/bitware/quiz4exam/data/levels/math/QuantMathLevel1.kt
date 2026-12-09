package `in`.bitware.quiz4exam.data.levels.math

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 1: Number System, HCF & LCM
 */
object QuantMathLevel1 {
    const val TOPIC_EN = "Number System, HCF & LCM"
    const val TOPIC_HI = "संख्या पद्धति, म.स.प. एवं ल.स.प."

    val questions: List<Question> = listOf(
        Question(
            id = 501,
            questionText = "Find the HCF of 36, 54, and 72.",
            options = listOf("12", "18", "9", "24"),
            correctOptionIndex = 1,
            category = "Quantitative Aptitude",
            explanation = "36 = 18 × 2, 54 = 18 × 3, 72 = 18 × 4. The greatest common factor dividing all three numbers is 18."
        ),
        Question(
            id = 502,
            questionText = "Find the LCM of 12, 16, and 24.",
            options = listOf("48", "96", "36", "72"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Prime factorizations: 12 = 2² × 3, 16 = 2⁴, 24 = 2³ × 3. LCM = 2⁴ × 3 = 16 × 3 = 48."
        ),
        Question(
            id = 503,
            questionText = "Which of the following numbers is completely divisible by 9?",
            options = listOf("45321", "54828", "67123", "34512"),
            correctOptionIndex = 1,
            category = "Quantitative Aptitude",
            explanation = "A number is divisible by 9 if the sum of its digits is a multiple of 9. For 54828: 5 + 4 + 8 + 2 + 8 = 27, which is divisible by 9."
        ),
        Question(
            id = 504,
            questionText = "What is the sum of the first 20 natural numbers?",
            options = listOf("190", "210", "200", "220"),
            correctOptionIndex = 1,
            category = "Quantitative Aptitude",
            explanation = "Using formula S = [n(n + 1)] / 2. Here n = 20: S = (20 × 21) / 2 = 210."
        ),
        Question(
            id = 505,
            questionText = "The product of two numbers is 1280 and their HCF is 8. What is their LCM?",
            options = listOf("160", "140", "180", "120"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Product of two numbers = HCF × LCM. Therefore, LCM = 1280 / 8 = 160."
        ),
        Question(
            id = 506,
            questionText = "Find the unit digit in the product: (2467)^153 × (341)^72.",
            options = listOf("7", "1", "3", "9"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Cyclicity of 7 is 4. 153 mod 4 = 1, so unit digit of (2467)^153 is 7¹ = 7. Unit digit of any power of 1 is 1. Product = 7 × 1 = 7."
        ),
        Question(
            id = 507,
            questionText = "How many prime numbers are there between 1 and 50?",
            options = listOf("12", "14", "15", "16"),
            correctOptionIndex = 2,
            category = "Quantitative Aptitude",
            explanation = "The 15 prime numbers are: 2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47."
        ),
        Question(
            id = 508,
            questionText = "When a number is divided by 56, the remainder is 29. If the same number is divided by 8, what will be the remainder?",
            options = listOf("4", "5", "3", "7"),
            correctOptionIndex = 1,
            category = "Quantitative Aptitude",
            explanation = "Since 56 is completely divisible by 8, divide the first remainder 29 by 8. 29 = (8 × 3) + 5. The remainder is 5."
        ),
        Question(
            id = 509,
            questionText = "Find the value of: (1/2 + 2/3) ÷ (5/6).",
            options = listOf("7/5", "5/7", "1", "6/5"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "(1/2 + 2/3) = (3 + 4)/6 = 7/6. Now, (7/6) ÷ (5/6) = (7/6) × (6/5) = 7/5."
        ),
        Question(
            id = 510,
            questionText = "The sum of three consecutive even integers is 54. What is the smallest of these integers?",
            options = listOf("14", "16", "18", "20"),
            correctOptionIndex = 1,
            category = "Quantitative Aptitude",
            explanation = "Let the integers be x, x+2, x+4. 3x + 6 = 54 => 3x = 48 => x = 16."
        )
    )
}
