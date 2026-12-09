package `in`.bitware.quiz4exam.data.levels.reasoning

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 5: Blood Relations
 */
object ReasoningLevel5 {
    const val TOPIC_EN = "Blood Relations"
    const val TOPIC_HI = "रक्त संबंध"

    val questions: List<Question> = listOf(
        Question(
            id = 641,
            questionText = "Pointing to a photograph of a man, Rahul said, \"He is the only son of the mother of my father.\" How is Rahul related to the man?",
            options = listOf("Son", "Brother", "Father", "Nephew"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Mother of Rahul's father = Rahul's paternal grandmother. The only son of Rahul's grandmother = Rahul's father. Thus, the man is Rahul's father, which makes Rahul his son."
        ),
        Question(
            id = 642,
            questionText = "A is B's sister. C is B's mother. D is C's father. E is D's mother. Then, how is A related to D?",
            options = listOf("Granddaughter", "Daughter", "Grandmother", "Sister"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "A is the sister of B, and C is the mother of B, so A is C's daughter. D is C's father, therefore A is the daughter's daughter (granddaughter) of D."
        ),
        Question(
            id = 643,
            questionText = "Pointing to a woman, a man says, \"Her mother is the only daughter of my mother-in-law.\" How is the man related to the woman?",
            options = listOf("Father", "Brother", "Husband", "Uncle"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "The only daughter of the man's mother-in-law is the man's wife. Since the woman's mother is the man's wife, the man is the woman's father."
        ),
        Question(
            id = 644,
            questionText = "P is the brother of Q. M is the sister of Q. T is the brother of P. J is the mother of M. How is J related to T?",
            options = listOf("Mother", "Aunt", "Sister", "Daughter"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "P, Q, M, and T are all children of the same parents (siblings). Because J is the mother of M, she is the mother of all the siblings, including T."
        ),
        Question(
            id = 645,
            questionText = "Introducing a boy, a girl said, \"He is the son of the daughter of the father of my maternal uncle.\" How is the boy related to the girl?",
            options = listOf("Brother", "Uncle", "Father", "Cousin"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Father of maternal uncle = maternal grandfather. Daughter of maternal grandfather = girl's mother. Son of girl's mother = girl's brother."
        ),
        Question(
            id = 646,
            questionText = "A and B are brothers. C and D are sisters. A's son is D's brother. How is B related to C?",
            options = listOf("Uncle", "Father", "Brother", "Grandfather"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "A's son is the brother of D and C, meaning C and D are daughters of A. B is A's brother, so B is the paternal uncle of C."
        ),
        Question(
            id = 647,
            questionText = "Pointing towards a person, a man said to a woman, \"His mother is the only daughter of your father.\" How is the woman related to that person?",
            options = listOf("Mother", "Sister", "Aunt", "Daughter"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "The only daughter of the woman's father is the woman herself. Thus, the person's mother is the woman herself."
        ),
        Question(
            id = 648,
            questionText = "If 'A × B' means A is the father of B, and 'A + B' means A is the brother of B, which expression proves that C is the son of M?",
            options = listOf("M × C + F", "M + C × F", "C × M + F", "M + F × C"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "In M × C + F, M is the father of C, and C + F shows that C is a male (brother of F). Together, this establishes that C is the son of M."
        ),
        Question(
            id = 649,
            questionText = "Deepak is the brother of Ravi. Reena is the sister of Atul. Ravi is the son of Reena. How is Deepak related to Reena?",
            options = listOf("Son", "Nephew", "Brother", "Father"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Ravi is Reena's son. Since Deepak is Ravi's brother, Deepak is also the son of Reena."
        ),
        Question(
            id = 650,
            questionText = "A woman introduces a man as the son of the brother of her mother. How is the man related to the woman?",
            options = listOf("Cousin", "Brother", "Uncle", "Nephew"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "The brother of the woman's mother is her maternal uncle. The son of a maternal uncle is a maternal cousin."
        )
    )
}
