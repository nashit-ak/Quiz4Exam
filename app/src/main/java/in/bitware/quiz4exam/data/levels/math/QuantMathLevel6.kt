package `in`.bitware.quiz4exam.data.levels.math

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 6: Average, Ages & Mixtures
 */
object QuantMathLevel6 {
    const val TOPIC_EN = "Average, Ages & Mixtures"
    const val TOPIC_HI = "औसत, आयु संबंधी प्रश्न एवं मिश्रण"

    val questions: List<Question> = listOf(
        Question(
            id = 551,
            questionText = "The average of 5 consecutive odd numbers is 27. What is the product of the smallest and largest numbers?",
            options = listOf("713", "675", "725", "693"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "The average of consecutive numbers is the middle number = 27. The numbers are 23, 25, 27, 29, 31. Product of smallest (23) and largest (31) = 23 × 31 = 713."
        ),
        Question(
            id = 552,
            questionText = "The average age of 30 students in a class is 14 years. When the teacher's age is included, the average increases by 1 year. Find teacher's age.",
            options = listOf("45 years", "44 years", "42 years", "40 years"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Teacher's age = New Average + (Number of previous people × increase) = 15 + (30 × 1) = 45 years."
        ),
        Question(
            id = 553,
            questionText = "The average score of 8 innings of a batsman is 45. How many runs must he score in the 9th inning to raise his average to 50?",
            options = listOf("90", "85", "95", "100"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Required runs = (9 × 50) - (8 × 45) = 450 - 360 = 90 runs."
        ),
        Question(
            id = 554,
            questionText = "Present ages of father and son are in the ratio 7 : 2. After 5 years, their ages will be in the ratio 8 : 3. Find the present age of the father.",
            options = listOf("35 years", "28 years", "42 years", "49 years"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "(7x + 5) / (2x + 5) = 8 / 3 => 21x + 15 = 16x + 40 => 5x = 25 => x = 5. Father's age = 7 × 5 = 35 years."
        ),
        Question(
            id = 555,
            questionText = "Ten years ago, the ratio of ages of A and B was 3 : 2. Ten years hence, their ages will be in the ratio 4 : 3. Find the sum of their present ages.",
            options = listOf("120 years", "140 years", "100 years", "80 years"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "(3x + 20) / (2x + 20) = 4 / 3 => 9x + 60 = 8x + 80 => x = 20. Ten years ago, their ages were 60 and 40. Their present ages are 70 and 50. Sum = 70 + 50 = 120 years."
        ),
        Question(
            id = 556,
            questionText = "In what ratio must a grocer mix tea at ₹60/kg with tea at ₹75/kg to get a mixture worth ₹65/kg?",
            options = listOf("2 : 1", "1 : 2", "3 : 2", "2 : 3"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "By Allegation Rule: (75 - 65) / (65 - 60) = 10 / 5 = 2 / 1. Ratio = 2 : 1."
        ),
        Question(
            id = 557,
            questionText = "A mixture of 40 liters contains milk and water in the ratio 3 : 1. How much water must be added to make the ratio 2 : 1?",
            options = listOf("5 liters", "4 liters", "6 liters", "7.5 liters"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Milk = (3/4) × 40 = 30L, Water = 10L. Required: 30 / (10 + x) = 2 / 1 => 20 + 2x = 30 => 2x = 10 => x = 5 liters."
        ),
        Question(
            id = 558,
            questionText = "A vessel has 60 liters of pure milk. 12 liters are drawn out and replaced by water. This process is repeated once more. How much milk is left?",
            options = listOf("38.4 liters", "36 liters", "40.2 liters", "35.5 liters"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Remaining milk = Total × [1 - (x / Total)]² = 60 × [1 - 12/60]² = 60 × (4/5)² = 60 × 16/25 = 38.4 liters."
        ),
        Question(
            id = 559,
            questionText = "The average of marks of 14 students was calculated as 71. But it was later found that the marks of one student were wrongly entered as 56 instead of 42. Find the correct average.",
            options = listOf("70", "69", "72", "70.5"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Error = 56 - 42 = 14 excess. Decrease in average = 14 / 14 = 1. Correct average = 71 - 1 = 70."
        ),
        Question(
            id = 560,
            questionText = "The average weight of 8 persons increases by 2.5 kg when a new person comes in place of one of them weighing 65 kg. Find weight of the new person.",
            options = listOf("85 kg", "80 kg", "75 kg", "82.5 kg"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Weight of new person = Replaced weight + (Total persons × increase) = 65 + (8 × 2.5) = 65 + 20 = 85 kg."
        )
    )
}
