package `in`.bitware.quiz4exam.data.levels.math

import `in`.bitware.quiz4exam.data.model.Question

/**
 * Level 10: Geometry, Mensuration & Basic Data Interpretation
 */
object QuantMathLevel10 {
    const val TOPIC_EN = "Geometry, Mensuration & Basic Data Interpretation"
    const val TOPIC_HI = "ज्यामिति, क्षेत्रमिति एवं समंकों की व्याख्या"

    val questions: List<Question> = listOf(
        Question(
            id = 591,
            questionText = "The length and breadth of a rectangular field are in the ratio 4 : 3 and its area is 300 m². Find the cost of fencing it at ₹15 per meter.",
            options = listOf("₹1,050", "₹900", "₹1,200", "₹1,000"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "4x × 3x = 300 => 12x² = 300 => x² = 25 => x = 5. Length = 20 m, Breadth = 15 m. Perimeter = 2(20 + 15) = 70 m. Cost = 70 × 15 = ₹1,050."
        ),
        Question(
            id = 592,
            questionText = "The area of an equilateral triangle is 16√3 cm². Find the length of its side.",
            options = listOf("8 cm", "6 cm", "4 cm", "10 cm"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Area = (√3 / 4) × a² = 16√3 => a² = 64 => a = 8 cm."
        ),
        Question(
            id = 593,
            questionText = "If the radius of a sphere is doubled, how many times does its volume become?",
            options = listOf("8 times", "4 times", "6 times", "2 times"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Volume of a sphere is proportional to r³. If radius is doubled (2r), volume becomes 2³ = 8 times."
        ),
        Question(
            id = 594,
            questionText = "A cylinder has a base radius of 7 cm and a height of 10 cm. Find its curved surface area (Use π = 22/7).",
            options = listOf("440 cm²", "380 cm²", "420 cm²", "460 cm²"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Curved surface area = 2πrh = 2 × (22/7) × 7 × 10 = 440 cm²."
        ),
        Question(
            id = 595,
            questionText = "The diagonals of a rhombus are 16 cm and 12 cm. What is the perimeter of the rhombus?",
            options = listOf("40 cm", "32 cm", "48 cm", "36 cm"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Half diagonals are 8 cm and 6 cm. Side = √(8² + 6²) = √(64 + 36) = √100 = 10 cm. Perimeter = 4 × 10 = 40 cm."
        ),
        Question(
            id = 596,
            questionText = "Find the volume of a cone whose base radius is 6 cm and slant height is 10 cm (Use π = 3.14).",
            options = listOf("301.44 cm³", "280.50 cm³", "314.16 cm³", "320.00 cm³"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Height h = √(10² - 6²) = √(100 - 36) = √64 = 8 cm. Volume = (1/3)πr²h = (1/3) × 3.14 × 36 × 8 = 301.44 cm³."
        ),
        Question(
            id = 597,
            questionText = "The inner angles of a triangle are in the ratio 2 : 3 : 5. What is the measure of the largest angle?",
            options = listOf("90°", "75°", "80°", "100°"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Total parts = 2 + 3 + 5 = 10. Sum of angles = 180°. Largest angle = (5/10) × 180° = 90°."
        ),
        Question(
            id = 598,
            questionText = "In a pie-chart representing expenditure, the angle corresponding to education expenses is 72°. What percentage of total expenditure is spent on education?",
            options = listOf("20%", "25%", "18%", "15%"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Total circle angle = 360°. Percentage = (72° / 360°) × 100 = (1/5) × 100 = 20%."
        ),
        Question(
            id = 599,
            questionText = "The perimeter of a semi-circle is 36 cm. What is its diameter? (Use π = 22/7)",
            options = listOf("14 cm", "7 cm", "21 cm", "28 cm"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Perimeter = πr + 2r = r(22/7 + 2) = r(36/7). 36 = r(36/7) => r = 7 cm. Diameter = 2r = 14 cm."
        ),
        Question(
            id = 600,
            questionText = "The median of the numbers: 12, 15, 11, 19, 8, 21, 14 is:",
            options = listOf("14", "15", "12", "13"),
            correctOptionIndex = 0,
            category = "Quantitative Aptitude",
            explanation = "Arranging in ascending order: 8, 11, 12, 14, 15, 19, 21. There are 7 items, so median is the 4th value = 14."
        )
    )
}
