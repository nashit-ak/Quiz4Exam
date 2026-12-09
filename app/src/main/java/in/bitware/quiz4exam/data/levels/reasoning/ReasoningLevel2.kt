package `in`.bitware.quiz4exam.data.levels.reasoning

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 2: Coding & Decoding
 */
object ReasoningLevel2 {
    const val TOPIC_EN = "Coding & Decoding"
    const val TOPIC_HI = "कूटलेखन एवं कूटवाचन"

    val questions: List<Question> = listOf(
        Question(
            id = 611,
            questionText = "In a certain code language, if 'MADRAS' is coded as 'NBESBT', how is 'BOMBAY' coded?",
            options = listOf("CPNCBZ", "CPNCBY", "CPOCBZ", "CQOCBZ"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Each letter is shifted forward by +1: M+1=N, A+1=B, D+1=E, R+1=S, A+1=B, S+1=T. Similarly, B+1=C, O+1=P, M+1=N, B+1=C, A+1=B, Y+1=Z, giving CPNCBZ."
        ),
        Question(
            id = 612,
            questionText = "If 'ROSE' is coded as '6821', 'CHAIR' is coded as '73456', and 'PREACH' is coded as '961473', what is the code for 'SEARCH'?",
            options = listOf("214673", "214763", "124673", "216473"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Direct letter substitution coding: S=2, E=1, A=4, R=6, C=7, H=3. Therefore, SEARCH = 214673."
        ),
        Question(
            id = 613,
            questionText = "If 'TEACHER' is coded as 'VGCEJGT', how is 'CHILDREN' coded in that language?",
            options = listOf("EJKNFTGP", "EJKNFTHP", "EJKMFTGP", "FKLNFTGP"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Each letter is shifted forward by +2: C+2=E, H+2=J, I+2=K, L+2=N, D+2=F, R+2=T, E+2=G, N+2=P. Hence, CHILDREN becomes EJKNFTGP."
        ),
        Question(
            id = 614,
            questionText = "If A = 2, B = 4, C = 6, and the rule continues, what is the numerical value of the word 'BOX'?",
            options = listOf("82", "80", "84", "78"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Each letter's value is twice its alphabetical position: B = 2 × 2 = 4, O = 15 × 2 = 30, X = 24 × 2 = 48. Total = 4 + 30 + 48 = 82."
        ),
        Question(
            id = 615,
            questionText = "If 'white' is called 'blue', 'blue' is called 'red', 'red' is called 'yellow', 'yellow' is called 'green', and 'green' is called 'black', what is the color of human blood?",
            options = listOf("yellow", "red", "blue", "green"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Human blood is red. According to the code language given, 'red' is called 'yellow'."
        ),
        Question(
            id = 616,
            questionText = "If 'ROAD' is written as 'URDG', how is 'SWAN' written in that code?",
            options = listOf("VZDQ", "VYDQ", "VZDP", "UXDQ"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Each letter is shifted forward by +3: S+3=V, W+3=Z, A+3=D, N+3=Q. Thus, SWAN becomes VZDQ."
        ),
        Question(
            id = 617,
            questionText = "In a code language, 'pit dar na' means 'you are good', 'dar tok pa' means 'good and bad', and 'na tim tok' means 'they are bad'. Which word represents 'they'?",
            options = listOf("tim", "na", "tok", "pit"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "From (1) and (3), 'na' = 'are'. From (2) and (3), 'tok' = 'bad'. In statement (3), the remaining code 'tim' corresponds to 'they'."
        ),
        Question(
            id = 618,
            questionText = "If 'RACKET' is coded as 'TCEKGV', how is 'PLAYER' coded in the same pattern?",
            options = listOf("RNCAGT", "RNCAHT", "RMBAHT", "ROCAHT"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Each letter is shifted by +2: P+2=R, L+2=N, A+2=C, Y+2=A, E+2=G, R+2=T. So PLAYER becomes RNCAGT."
        ),
        Question(
            id = 619,
            questionText = "If 'GLOVE' is coded as '7-12-15-22-5', how is 'SHIRT' coded?",
            options = listOf("19-8-9-18-20", "19-7-9-18-20", "18-8-9-18-20", "19-8-10-18-20"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Letters are coded directly by their alphabetical positions: S=19, H=8, I=9, R=18, T=20."
        ),
        Question(
            id = 620,
            questionText = "If 'DELHI' is coded as 'CCIDD', how is 'BOMBAY' coded following the decreasing offset pattern (-1, -2, -3, -4, -5, -6)?",
            options = listOf("AMJXVS", "AMKXVS", "ALJXVS", "BMJXVS"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "B-1=A, O-2=M, M-3=J, B-4=X (28-4=24), A-5=V (27-5=22), Y-6=S (25-6=19). Hence, AMJXVS."
        )
    )
}
