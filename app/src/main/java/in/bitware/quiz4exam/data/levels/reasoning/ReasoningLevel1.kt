package `in`.bitware.quiz4exam.data.levels.reasoning

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 1: Number & Alphabet Series
 */
object ReasoningLevel1 {
    const val TOPIC_EN = "Number & Alphabet Series"
    const val TOPIC_HI = "संख्या एवं वर्णमाला श्रृंखला"

    val questions: List<Question> = listOf(
        Question(
            id = 601,
            questionText = "Find the next term in the series: 3, 7, 15, 31, 63, ?",
            options = listOf("127", "125", "120", "131"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Pattern: (Previous number × 2) + 1. 3×2+1=7, 7×2+1=15, 15×2+1=31, 31×2+1=63, 63×2+1 = 127."
        ),
        Question(
            id = 602,
            questionText = "Find the missing term: 2, 6, 12, 20, 30, ?",
            options = listOf("42", "40", "44", "46"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Pattern: n(n + 1) or successive even additions (+4, +6, +8, +10, +12). 30 + 12 = 42."
        ),
        Question(
            id = 603,
            questionText = "Find the next letter in the series: B, D, G, K, P, ?",
            options = listOf("V", "W", "U", "X"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Position shifts: B(+2) = D, D(+3) = G, G(+4) = K, K(+5) = P, P(+6) = V (16 + 6 = 22nd letter)."
        ),
        Question(
            id = 604,
            questionText = "Find the next number in the series: 1, 4, 9, 16, 25, 36, ?",
            options = listOf("49", "64", "48", "50"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "The series consists of consecutive squares: 1², 2², 3², 4², 5², 6², 7² = 49."
        ),
        Question(
            id = 605,
            questionText = "Complete the alphanumeric series: A2Z, C4X, E8V, G16T, ?",
            options = listOf("I32R", "I32S", "H32R", "I16R"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "First letters increase by +2 (A, C, E, G, I). Middle numbers double (2, 4, 8, 16, 32). Last letters decrease by -2 from end (Z, X, V, T, R). Hence, I32R."
        ),
        Question(
            id = 606,
            questionText = "Find the next term in the series: 11, 13, 17, 19, 23, ?",
            options = listOf("29", "25", "27", "31"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Consecutive prime numbers sequence: 11, 13, 17, 19, 23, followed by 29."
        ),
        Question(
            id = 607,
            questionText = "Which number replaces the question mark? 120, 99, 80, 63, 48, ?",
            options = listOf("35", "38", "32", "30"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Pattern is (n² - 1): 11²-1=120, 10²-1=99, 9²-1=80, 8²-1=63, 7²-1=48, 6²-1=35. Differences are decreasing odd numbers: -21, -19, -17, -15, -13."
        ),
        Question(
            id = 608,
            questionText = "Complete the letter series: C, F, I, L, O, ?",
            options = listOf("R", "S", "Q", "T"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Each letter advances by +3 positions: C(3), F(6), I(9), L(12), O(15), and 15 + 3 = 18 which is R."
        ),
        Question(
            id = 609,
            questionText = "Find the next number in the series: 4, 18, 48, 100, 180, ?",
            options = listOf("294", "280", "290", "300"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Pattern: n³ - n²: 2³-2²=4, 3³-3²=18, 4³-4²=48, 5³-5²=100, 6³-6²=180, 7³-7² = 343 - 49 = 294."
        ),
        Question(
            id = 610,
            questionText = "Find the missing term in the sequence: AZ, BY, CX, DW, ?",
            options = listOf("EV", "FU", "EW", "EU"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Pairs of opposite alphabet letters whose positional sum equals 27: A(1)+Z(26)=27, B(2)+Y(25)=27, C(3)+X(24)=27, D(4)+W(23)=27, E(5)+V(22)=27."
        )
    )
}
