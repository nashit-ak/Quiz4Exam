package `in`.bitware.quiz4exam.data.levels.reasoning

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 4: Classification & Odd One Out
 */
object ReasoningLevel4 {
    const val TOPIC_EN = "Classification & Odd One Out"
    const val TOPIC_HI = "वर्गीकरण एवं भिन्न पद"

    val questions: List<Question> = listOf(
        Question(
            id = 631,
            questionText = "Find the odd one out among the following items:",
            options = listOf("Potato", "Apple", "Mango", "Orange"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Potato is an underground root vegetable/tuber, whereas Apple, Mango, and Orange are fruits."
        ),
        Question(
            id = 632,
            questionText = "Find the odd number out from the given group:",
            options = listOf("144", "27", "64", "125"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "144 is a square (12²), whereas 27 (3³), 64 (4³), and 125 (5³) are cubes of natural numbers."
        ),
        Question(
            id = 633,
            questionText = "Which one of the following does not belong to the group?",
            options = listOf("Plastic", "Copper", "Silver", "Gold"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Copper, Silver, and Gold are elemental metals and electrical conductors, while Plastic is a synthetic polymer and an electrical insulator."
        ),
        Question(
            id = 634,
            questionText = "Choose the geometric shape that is different from the others:",
            options = listOf("Circle", "Triangle", "Square", "Rectangle"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "A circle is a curved closed shape with no vertices or straight edges, while triangles, squares, and rectangles are polygons composed of straight line segments."
        ),
        Question(
            id = 635,
            questionText = "Find the number that does not fit with the rest of the group:",
            options = listOf("27", "13", "17", "23"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "13, 17, and 23 are prime numbers, whereas 27 is a composite number (3 × 3 × 3)."
        ),
        Question(
            id = 636,
            questionText = "Identify the organ that is different from the others:",
            options = listOf("Kidney", "Eye", "Ear", "Nose"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Eye, Ear, and Nose are external sense organs, whereas Kidney is an internal excretory organ."
        ),
        Question(
            id = 637,
            questionText = "Find the odd letter pair out based on alphabet intervals:",
            options = listOf("PQ", "BD", "EG", "KM"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "In BD (B+2=D), EG (E+2=G), and KM (K+2=M), the second letter is +2 positions ahead. In PQ, Q is only +1 ahead."
        ),
        Question(
            id = 638,
            questionText = "Select the pair that does NOT follow the animal sound association:",
            options = listOf("Cow : Chirp", "Dog : Bark", "Horse : Neigh", "Cat : Meow"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Dogs bark, horses neigh, and cats meow. A cow moos or lows, while birds chirp."
        ),
        Question(
            id = 639,
            questionText = "Find the odd number out based on cube pattern arithmetic: 28, 65, 126, 215",
            options = listOf("215", "28", "65", "126"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "28 = 3³ + 1, 65 = 4³ + 1, 126 = 5³ + 1 (all are n³ + 1). But 215 = 6³ - 1 (216 - 1)."
        ),
        Question(
            id = 640,
            questionText = "Which city is the odd one out among the following?",
            options = listOf("Bokaro", "Ranchi", "Patna", "Dispur"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Ranchi (Jharkhand), Patna (Bihar), and Dispur (Assam) are state capitals. Bokaro is an industrial city in Jharkhand."
        )
    )
}
