package `in`.bitware.quiz4exam.data.levels.reasoning

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 10: Non-Verbal Reasoning, Mirror & Water Images
 */
object ReasoningLevel10 {
    const val TOPIC_EN = "Non-Verbal Reasoning, Mirror & Water Images"
    const val TOPIC_HI = "गैर-मौखिक तर्क, दर्पण एवं जल प्रतिबिंब"

    val questions: List<Question> = listOf(
        Question(
            id = 691,
            questionText = "How many capital letters of the English alphabet have identical vertical mirror images to their original letters?",
            options = listOf("11", "9", "8", "13"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "There are 11 letters with vertical symmetry: A, H, I, M, O, T, U, V, W, X, Y."
        ),
        Question(
            id = 692,
            questionText = "If a clock seen through a plane mirror appears to show 8:20, what is the actual real time?",
            options = listOf("3:40", "4:40", "3:20", "4:20"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Using the standard 12-hour mirror formula (11:60 - Mirror Time): 11:60 - 8:20 = 3:40."
        ),
        Question(
            id = 693,
            questionText = "If an analog clock shows 3:15, what time will it appear to indicate when viewed in a plane vertical mirror?",
            options = listOf("8:45", "9:45", "8:15", "9:15"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Mirror Time = 11:60 - 3:15 = 8:45."
        ),
        Question(
            id = 694,
            questionText = "Which of the following capital letters possesses horizontal reflection symmetry and looks identical in a water reflection?",
            options = listOf("H", "A", "M", "V"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "The letter 'H' has horizontal bilateral symmetry across its middle axis, so its reflection in water is identical to the original letter."
        ),
        Question(
            id = 695,
            questionText = "A clock seen in a mirror shows quarter past 9 (9:15). What is the exact actual time?",
            options = listOf("2:45", "3:45", "2:15", "3:15"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Actual time = 11:60 - 9:15 = 2:45 (quarter to 3)."
        ),
        Question(
            id = 696,
            questionText = "How many capital English letters possess BOTH vertical (plane mirror) and horizontal (water) reflection symmetry?",
            options = listOf("4", "2", "6", "8"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "The 4 letters H, I, O, and X have both horizontal and vertical axes of symmetry, looking unchanged in both mirror and water images."
        ),
        Question(
            id = 697,
            questionText = "When a mirror is placed horizontally beneath an object (water reflection), which geometrical transformation occurs?",
            options = listOf("Top and bottom invert, while left and right remain in same order", "Left and right invert, while top and bottom remain unchanged", "Both axes are inverted simultaneously", "No change occurs"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "In water or horizontal mirror reflection, the vertical coordinates invert (top becomes bottom and bottom becomes top), whereas the lateral (left-right) positions remain unaltered."
        ),
        Question(
            id = 698,
            questionText = "If a clock reflection in water indicates 4:40, what is the actual correct time?",
            options = listOf("1:50", "2:50", "1:20", "2:20"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Using water reflection formula: Subtract from 17:90 (which equals 18:30). 17:90 - 4:40 = 13:50, which corresponds to 1:50 on a 12-hour clock."
        ),
        Question(
            id = 699,
            questionText = "Which single digit from 0 to 9 has identical water (horizontal) and mirror (vertical) reflection symmetry?",
            options = listOf("8", "6", "4", "2"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "The digit 8 (and 0) possesses both vertical and horizontal symmetry, remaining unchanged under both mirror and water reflections."
        ),
        Question(
            id = 700,
            questionText = "Which of the following capital English letters looks exactly identical in a plane mirror?",
            options = listOf("M", "B", "P", "R"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "The letter 'M' possesses vertical bilateral symmetry, making its vertical mirror image identical to the original letter."
        )
    )
}
