package `in`.bitware.quiz4exam.data.levels.reasoning

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 7: Order, Ranking & Time Sequence
 */
object ReasoningLevel7 {
    const val TOPIC_EN = "Order, Ranking & Time Sequence"
    const val TOPIC_HI = "क्रम, स्थान एवं समय अनुक्रम"

    val questions: List<Question> = listOf(
        Question(
            id = 661,
            questionText = "In a class of 45 students, Rohit's rank is 18th from the top. What is his rank from the bottom?",
            options = listOf("28th", "27th", "29th", "26th"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Formula: Total = (Rank from top + Rank from bottom) - 1. 45 = (18 + R) - 1 => 45 = 17 + R => R = 28th."
        ),
        Question(
            id = 662,
            questionText = "In a row of trees, one particular tree is 7th from either end of the row. How many trees are there in the row?",
            options = listOf("13", "14", "12", "15"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Total trees = (Position from Left + Position from Right) - 1 = (7 + 7) - 1 = 13 trees."
        ),
        Question(
            id = 663,
            questionText = "In a row of boys, Srinath is 7th from the left and Venkat is 12th from the right. If they interchange their positions, Srinath becomes 22nd from the left. How many boys are there in the row?",
            options = listOf("33", "34", "31", "32"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "After swapping, Srinath sits at Venkat's original position (12th from right). Total boys = (Srinath's new left position + Venkat's original right position) - 1 = (22 + 12) - 1 = 33."
        ),
        Question(
            id = 664,
            questionText = "Suresh is 7 ranks ahead of Ashok in a class of 39 students. If Ashok's rank is 17th from the last, what is Suresh's rank from the start?",
            options = listOf("16th", "14th", "15th", "17th"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Ashok's rank from the start = (39 - 17) + 1 = 23rd. Suresh is 7 ranks ahead of Ashok: 23 - 7 = 16th rank from the start."
        ),
        Question(
            id = 665,
            questionText = "In a row of children, Ravi is 4th from left and Shyam is 7th from right. Upon interchanging places, Ravi becomes 15th from left. What is Shyam's new position from right?",
            options = listOf("18th", "17th", "19th", "16th"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Ravi shifted forward by 15 - 4 = 11 places. Shyam will shift by the same 11 places: 7 + 11 = 18th from the right."
        ),
        Question(
            id = 666,
            questionText = "A reaches a meeting place 20 minutes before 8:50 am and finds himself 30 minutes earlier than a man who is 40 minutes late. What was the scheduled meeting time?",
            options = listOf("8:20 am", "8:10 am", "8:05 am", "8:30 am"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "A arrived at 8:50 - 20 min = 8:30 am. The second man arrived 30 min later at 9:00 am. Since this man was 40 minutes late, the scheduled time was 9:00 - 40 min = 8:20 am."
        ),
        Question(
            id = 667,
            questionText = "If the 3rd day of a month is Monday, which day of the week will be the 5th day after the 21st of that month?",
            options = listOf("Wednesday", "Tuesday", "Thursday", "Friday"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Target date = 21 + 5 = 26th day. Difference in days = 26 - 3 = 23 days. 23 mod 7 = 2 odd days. Monday + 2 days = Wednesday."
        ),
        Question(
            id = 668,
            questionText = "Manoj and Sachin rank 7th and 11th from the top in a class of 31 students. What will be their respective ranks from the bottom?",
            options = listOf("25th and 21st", "24th and 20th", "26th and 22nd", "25th and 22nd"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Manoj: 31 - 7 + 1 = 25th from bottom. Sachin: 31 - 11 + 1 = 21st from bottom."
        ),
        Question(
            id = 669,
            questionText = "In a row of 30 girls, when Radhika was shifted by 4 places to her right, she became 8th from the right end. What was her original position from the left?",
            options = listOf("19th", "18th", "20th", "21st"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Her shifted position from the left = 30 - 8 + 1 = 23rd. Shifting back 4 places to the left gives her original position: 23 - 4 = 19th."
        ),
        Question(
            id = 670,
            questionText = "Five friends P, Q, R, S, T run a race. P finished before Q but behind R. S finished before T but behind Q. Who won the race?",
            options = listOf("R", "P", "S", "T"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "From the clues: R > P > Q, and Q > S > T. Combining into a single ranking: R > P > Q > S > T. Thus, R finished first and won the race."
        )
    )
}
