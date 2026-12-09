package `in`.bitware.quiz4exam.data.levels.reasoning

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 3: Analogy & Similarity
 */
object ReasoningLevel3 {
    const val TOPIC_EN = "Analogy & Similarity"
    const val TOPIC_HI = "सादृश्यता एवं संबंध"

    val questions: List<Question> = listOf(
        Question(
            id = 621,
            questionText = "Moon : Satellite :: Earth : ?",
            options = listOf("Planet", "Sun", "Asteroid", "Solar System"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "The Moon is a natural satellite, whereas the Earth is a planet."
        ),
        Question(
            id = 622,
            questionText = "Clock : Time :: Thermometer : ?",
            options = listOf("Temperature", "Heat", "Radiation", "Energy"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "A clock is an instrument used to measure time, and a thermometer is an instrument used to measure temperature."
        ),
        Question(
            id = 623,
            questionText = "8 : 64 :: 11 : ?",
            options = listOf("121", "131", "110", "144"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "The relationship is n : n². 8² = 64, therefore 11² = 121."
        ),
        Question(
            id = 624,
            questionText = "Book : Author :: Statue : ?",
            options = listOf("Sculptor", "Painter", "Mason", "Architect"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "An author produces a book; a sculptor carves and creates a statue."
        ),
        Question(
            id = 625,
            questionText = "6 : 222 :: 7 : ?",
            options = listOf("350", "343", "336", "352"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "The pattern is n : (n³ + n). For 6: 6³ + 6 = 216 + 6 = 222. For 7: 7³ + 7 = 343 + 7 = 350."
        ),
        Question(
            id = 626,
            questionText = "Bird : Nest :: Horse : ?",
            options = listOf("Stable", "Sty", "Den", "Kennel"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "A bird lives in a nest; a horse is sheltered in a stable."
        ),
        Question(
            id = 627,
            questionText = "Botany : Plants :: Entomology : ?",
            options = listOf("Insects", "Birds", "Snakes", "Fossils"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Botany is the scientific study of plants; Entomology is the scientific study of insects."
        ),
        Question(
            id = 628,
            questionText = "25 : 37 :: 49 : ?",
            options = listOf("65", "64", "60", "70"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "25 = 5², and 37 = 6² + 1. Similarly, 49 = 7², so the next number is 8² + 1 = 64 + 1 = 65."
        ),
        Question(
            id = 629,
            questionText = "Doctor : Stethoscope :: Sculptor : ?",
            options = listOf("Chisel", "Anvil", "Trowel", "Pen"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "A stethoscope is a working tool of a doctor; a chisel is the primary sculpting tool of a sculptor."
        ),
        Question(
            id = 630,
            questionText = "Jharkhand : Ranchi :: Bihar : ?",
            options = listOf("Patna", "Gaya", "Muzaffarpur", "Bhagalpur"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Ranchi is the state capital of Jharkhand; Patna is the state capital of Bihar."
        )
    )
}
