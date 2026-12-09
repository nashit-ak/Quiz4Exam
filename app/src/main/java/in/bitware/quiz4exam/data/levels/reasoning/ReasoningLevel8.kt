package `in`.bitware.quiz4exam.data.levels.reasoning

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 8: Syllogism & Logical Deduction
 */
object ReasoningLevel8 {
    const val TOPIC_EN = "Syllogism & Logical Deduction"
    const val TOPIC_HI = "न्याय निगमन एवं तार्किक निष्कर्ष"

    val questions: List<Question> = listOf(
        Question(
            id = 671,
            questionText = "Statements: All mangoes are golden. No golden thing is cheap.\nConclusions:\nI. All mangoes are cheap.\nII. Golden things are not mangoes.\nIII. Mangoes are not cheap.",
            options = listOf("Only III follows", "Only I follows", "Both I and II follow", "All follow"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Since all mangoes are subset of golden things and no golden thing is cheap, mangoes can never be cheap (Mangoes are not cheap)."
        ),
        Question(
            id = 672,
            questionText = "Statements: Some cats are dogs. Some dogs are stones.\nConclusions:\nI. No cat is a stone.\nII. All dogs are cats.",
            options = listOf("Neither I nor II follows", "Only I follows", "Only II follows", "Both I and II follow"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Both premises are particular affirmative (I-type). In syllogism, no definite conclusion can be drawn between terms from two particular premises without additional linkage."
        ),
        Question(
            id = 673,
            questionText = "Statements: All pens are pencils. All pencils are books.\nConclusions:\nI. All pens are books.\nII. All books are pens.",
            options = listOf("Only I follows", "Only II follows", "Both I and II follow", "Neither I nor II follows"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "All A are B + All B are C yields 'All A are C' (All pens are books). The converse 'All books are pens' is not necessarily true."
        ),
        Question(
            id = 674,
            questionText = "Statements: No gentleman is poor. All poor are hard-working.\nConclusions:\nI. Some hard-working people are not gentlemen.\nII. No poor person is a gentleman.",
            options = listOf("Both I and II follow", "Only I follows", "Only II follows", "Neither follows"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "(I) The poor individuals are hard-working, and since no poor person is a gentleman, these particular hard-working people cannot be gentlemen. (II) 'No gentleman is poor' directly converts to 'No poor person is a gentleman'."
        ),
        Question(
            id = 675,
            questionText = "Statements: All books are papers. Some papers are desks.\nConclusions:\nI. Some books are desks.\nII. Some desks are papers.",
            options = listOf("Only II follows", "Only I follows", "Both I and II follow", "Neither follows"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "'Some papers are desks' converts directly to 'Some desks are papers'. There is no certain relationship established between books and desks."
        ),
        Question(
            id = 676,
            questionText = "Statements: Some cars are scooters. All scooters are buses.\nConclusions:\nI. Some cars are buses.\nII. Some buses are cars.",
            options = listOf("Both I and II follow", "Only I follows", "Only II follows", "Neither follows"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "The portion of cars that are scooters are also buses, so 'Some cars are buses' follows. By simple conversion, 'Some buses are cars' also follows."
        ),
        Question(
            id = 677,
            questionText = "Statements: All apples are fruits. No fruit is a vegetable.\nConclusions:\nI. No apple is a vegetable.\nII. Some fruits are apples.",
            options = listOf("Both I and II follow", "Only I follows", "Only II follows", "Neither follows"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Because apples are completely contained within fruits, and fruits are completely disjoint from vegetables, no apple can be a vegetable. Also, since all apples are fruits, some fruits are apples."
        ),
        Question(
            id = 678,
            questionText = "Statements: Some actors are singers. All singers are dancers.\nConclusions:\nI. Some actors are dancers.\nII. No singer is an actor.",
            options = listOf("Only I follows", "Only II follows", "Both follow", "Neither follows"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Some actors are singers, and all of those singers are dancers, meaning those actors are dancers. Conclusion II contradicts the given premise that some actors are singers."
        ),
        Question(
            id = 679,
            questionText = "Statements: All cups are plates. All plates are spoons.\nConclusions:\nI. All cups are spoons.\nII. Some spoons are cups.",
            options = listOf("Both I and II follow", "Only I follows", "Only II follows", "Neither follows"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "By transitivity, all cups are spoons. Since all cups are spoons, it follows directly by conversion that some spoons are cups."
        ),
        Question(
            id = 680,
            questionText = "Statements: Some papers are pens. All pencils are pens.\nConclusions:\nI. Some pens are pencils.\nII. Some pens are papers.",
            options = listOf("Both I and II follow", "Only I follows", "Only II follows", "Neither follows"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "'All pencils are pens' implies 'Some pens are pencils'. Also 'Some papers are pens' converts directly to 'Some pens are papers'. Both conclusions hold true."
        )
    )
}
