package `in`.bitware.quiz4exam.data.levels.reasoning

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 9: Mathematical Operations & Arithmetical Reasoning
 */
object ReasoningLevel9 {
    const val TOPIC_EN = "Mathematical Operations & Arithmetical Reasoning"
    const val TOPIC_HI = "गणितीय संक्रियाएं एवं अंकगणितीय तर्क"

    val questions: List<Question> = listOf(
        Question(
            id = 681,
            questionText = "If '+' means '÷', '-' means '×', '×' means '+', and '÷' means '-', what is the value of:\n36 × 12 + 4 ÷ 6 + 2 - 3?",
            options = listOf("30", "28", "32", "36"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Substitute operations: 36 + 12 ÷ 4 - 6 ÷ 2 × 3. Applying BODMAS: 12 ÷ 4 = 3, 6 ÷ 2 = 3, 3 × 3 = 9. Then 36 + 3 - 9 = 39 - 9 = 30."
        ),
        Question(
            id = 682,
            questionText = "In a group of cows and hens, the total number of legs is 14 more than twice the number of heads. How many cows are in the group?",
            options = listOf("7", "5", "9", "8"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Let cows = c, hens = h. Heads = c + h, Legs = 4c + 2h. Equation: 4c + 2h = 2(c + h) + 14 => 4c + 2h = 2c + 2h + 14 => 2c = 14 => c = 7 cows."
        ),
        Question(
            id = 683,
            questionText = "If 'P' denotes '÷', 'Q' denotes '×', 'R' denotes '+', and 'S' denotes '-', what is the value of: 18 Q 12 P 4 R 5 S 6?",
            options = listOf("53", "55", "51", "57"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "18 × 12 ÷ 4 + 5 - 6 = 18 × 3 + 5 - 6 = 54 + 5 - 6 = 59 - 6 = 53."
        ),
        Question(
            id = 684,
            questionText = "A shepherd has 17 sheep. All but nine died in an illness. How many living sheep were left with him?",
            options = listOf("9", "8", "0", "17"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "The phrasing 'all but nine died' indicates that 9 sheep did not die and therefore remain alive."
        ),
        Question(
            id = 685,
            questionText = "In an exam, a candidate scores 4 marks for each correct answer and loses 1 mark for each wrong answer. If he attempts all 60 questions and gets 130 marks, how many questions did he answer correctly?",
            options = listOf("38", "40", "36", "42"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Let correct answers = c. Wrong answers = 60 - c. Score equation: 4c - 1(60 - c) = 130 => 5c - 60 = 130 => 5c = 190 => c = 38."
        ),
        Question(
            id = 686,
            questionText = "Which interchange of signs makes the equation correct: 16 - 8 ÷ 4 + 5 × 2 = 8?",
            options = listOf("- and ÷", "+ and ×", "- and +", "÷ and ×"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Interchanging - and ÷ gives: 16 ÷ 8 - 4 + 5 × 2 = 2 - 4 + 10 = 8, which satisfies the equality."
        ),
        Question(
            id = 687,
            questionText = "A snail climbs 3 meters up a 10-meter slippery pole during the day and slips down 2 meters at night. On which day will the snail first reach the top of the pole?",
            options = listOf("8th day", "10th day", "7th day", "9th day"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Net gain each 24-hour cycle = 3 - 2 = 1 meter. After 7 full days and nights, it is at 7 meters. On the 8th day, it climbs 3 meters to reach 7 + 3 = 10 meters (the top) during the day before it can slip."
        ),
        Question(
            id = 688,
            questionText = "If 3 * 4 = 25 and 5 * 12 = 169, what is the value of 8 * 15?",
            options = listOf("289", "225", "256", "300"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Rule: a * b = a² + b². For 3 and 4: 3² + 4² = 9 + 16 = 25. For 5 and 12: 5² + 12² = 25 + 144 = 169. For 8 and 15: 8² + 15² = 64 + 225 = 289."
        ),
        Question(
            id = 689,
            questionText = "At a business conference, everyone shook hands with everyone else once. If a total of 66 handshakes took place, how many people attended the conference?",
            options = listOf("12", "11", "13", "14"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Handshakes formula = [n(n - 1)] / 2 = 66 => n(n - 1) = 132. Factoring 132 into consecutive integers: 12 × 11 = 132, so n = 12 people."
        ),
        Question(
            id = 690,
            questionText = "If 4 × 2 = 24, 3 × 5 = 53, and 6 × 7 = 76, what is the value of 8 × 9?",
            options = listOf("98", "89", "72", "17"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "The digits of the two multiplicands are reversed in position: (a × b) -> ba. For 8 × 9, swapping gives 98."
        )
    )
}
