package `in`.bitware.quiz4exam.data.levels.reasoning

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 6: Direction & Distance Sense
 */
object ReasoningLevel6 {
    const val TOPIC_EN = "Direction & Distance Sense"
    const val TOPIC_HI = "दिशा एवं दूरी परीक्षण"

    val questions: List<Question> = listOf(
        Question(
            id = 651,
            questionText = "Mohan walks 20 m North, turns right and walks 30 m, then turns right and walks 35 m, turns left and walks 15 m, and finally turns left and walks 15 m. In which direction and distance is he from the start?",
            options = listOf("45 m East", "30 m East", "45 m West", "35 m North"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "North-South net displacement: +20 - 35 + 15 = 0 m. East-West net displacement: +30 + 15 = 45 m East. He is 45 m directly East of the starting point."
        ),
        Question(
            id = 652,
            questionText = "A man starts from a point and walks 4 km South, then turns left and walks 2 km, then turns right and walks 4 km, and finally turns right and walks 2 km. How far is he from his starting point?",
            options = listOf("8 km", "6 km", "10 km", "12 km"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Southward distance = 4 km + 4 km = 8 km. Eastward distance of 2 km is canceled by the subsequent Westward walk of 2 km. Total straight-line distance = 8 km."
        ),
        Question(
            id = 653,
            questionText = "If South-East becomes North, North-East becomes West, and so on, what will West become under the same transformation?",
            options = listOf("South-East", "North-East", "South-West", "North-West"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "South-East turning into North represents a 135° counter-clockwise rotation. Rotating West by 135° counter-clockwise yields South-East."
        ),
        Question(
            id = 654,
            questionText = "One morning after sunrise, Suresh was standing facing a pole. The shadow of the pole fell exactly to his right. Which direction was Suresh facing?",
            options = listOf("South", "North", "East", "West"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "In the morning, the Sun is in the East, so shadows fall towards the West. If the shadow is to Suresh's right, West is on his right. Therefore, Suresh is facing South."
        ),
        Question(
            id = 655,
            questionText = "A person walks 5 km East, then turns North and walks 12 km. What is the shortest displacement between his starting and ending points?",
            options = listOf("13 km", "17 km", "15 km", "14 km"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Using the Pythagorean theorem: d = √(5² + 12²) = √(25 + 144) = √169 = 13 km."
        ),
        Question(
            id = 656,
            questionText = "A man is facing North-West. He turns 90° clockwise, then 180° anti-clockwise, and then another 90° anti-clockwise. Which direction is he facing now?",
            options = listOf("South-East", "South-West", "North-East", "West"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Net rotation: +90° - 180° - 90° = -180° (anti-clockwise). The direction directly opposite to North-West is South-East."
        ),
        Question(
            id = 657,
            questionText = "One evening before sunset, Rekha and Hema were talking face to face. If Hema's shadow was exactly to the right of Hema, which direction was Rekha facing?",
            options = listOf("South", "North", "East", "West"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "In the evening, shadows fall towards the East. Since the shadow is to Hema's right, Hema's right is East, so Hema is facing North. Since Rekha faces Hema, Rekha is facing South."
        ),
        Question(
            id = 658,
            questionText = "Village B is to the North of Village A; Village C is to the East of Village B; Village D is to the West of Village A. In which direction is Village C with respect to Village D?",
            options = listOf("North-East", "South-East", "North-West", "South-West"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Village C is North and East relative to A. Village D is West of A. Looking from D towards C, the direction is North and East, i.e., North-East."
        ),
        Question(
            id = 659,
            questionText = "Anuj walked 10 m West, turned left and walked 20 m, then turned left and walked 10 m, and finally turned right and walked 5 m. How far is he from his start?",
            options = listOf("25 meters", "20 meters", "30 meters", "15 meters"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "Net horizontal displacement: -10 m + 10 m = 0 m. Net vertical displacement: 20 m South + 5 m South = 25 m South. Distance = 25 m."
        ),
        Question(
            id = 660,
            questionText = "A clock shows 4:30. If the minute hand points to the East, in which direction does the hour hand point?",
            options = listOf("North-East", "South-East", "North-West", "South-West"),
            correctOptionIndex = 0,
            category = "Mental Ability",
            explanation = "At 4:30, the minute hand is at 6 (ordinarily South). If South is designated as East (a 90° counter-clockwise rotation), the hour hand between 4 and 5 (ordinarily South-East) rotates 90° counter-clockwise to point North-East."
        )
    )
}
