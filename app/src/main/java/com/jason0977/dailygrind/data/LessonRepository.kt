package com.jason0977.dailygrind.data

import com.jason0977.dailygrind.model.Lesson

object LessonRepository {

    val lessons = listOf(
        Lesson(
            day = 1,
            title = "A New Beginning",
            passageReference = "John 1:1–5",
            passageText = "Prototype summary: Jesus brings light and life into a world affected by darkness.",
            explanation = "This passage introduces Jesus as the eternal Word. His light gives us hope and direction, even when life feels uncertain.",
            reflectionQuestion = "Where do you need God's light and guidance today?"
        ),
        Lesson(
            day = 2,
            title = "You Are Known",
            passageReference = "Psalm 139:1–6",
            passageText = "Prototype summary: God knows us completely—our thoughts, actions, and daily lives.",
            explanation = "We do not need to hide from God. He understands us fully and continues to care for us personally.",
            reflectionQuestion = "How does knowing that God understands you change the way you approach Him?"
        ),
        Lesson(
            day = 3,
            title = "Trust the Path",
            passageReference = "Proverbs 3:5–6",
            passageText = "Prototype summary: Trust God rather than depending only on your own understanding.",
            explanation = "Faith does not mean understanding everything. It means allowing God to guide our choices while we continue taking responsible steps forward.",
            reflectionQuestion = "What situation are you finding difficult to trust God with?"
        ),
        Lesson(
            day = 4,
            title = "Do Not Worry",
            passageReference = "Matthew 6:25–34",
            passageText = "Prototype summary: Jesus teaches His followers not to let worry control their lives.",
            explanation = "Jesus points to God's care for creation as a reminder that our needs matter to Him. We can focus on today's responsibilities instead of carrying every future problem at once.",
            reflectionQuestion = "What is one worry you can place in God's hands today?"
        ),
        Lesson(
            day = 5,
            title = "Love Through Action",
            passageReference = "Luke 10:25–37",
            passageText = "Prototype summary: Jesus tells the story of a traveller who helps an injured stranger.",
            explanation = "The Good Samaritan demonstrates that loving our neighbour requires practical action, including kindness toward people outside our usual circles.",
            reflectionQuestion = "Who could you help through one small action today?"
        ),
        Lesson(
            day = 6,
            title = "Strength in Weakness",
            passageReference = "2 Corinthians 12:9–10",
            passageText = "Prototype summary: God's grace remains sufficient when we feel weak.",
            explanation = "Weakness does not make us useless. It can teach us humility, dependence on God, and compassion for other people.",
            reflectionQuestion = "What weakness could you approach with greater patience?"
        ),
        Lesson(
            day = 7,
            title = "Keep Moving Forward",
            passageReference = "Philippians 3:12–14",
            passageText = "Prototype summary: Paul encourages believers to keep pursuing the goal ahead.",
            explanation = "Growth is a continuing journey rather than instant perfection. What matters is learning from the past and faithfully taking the next step.",
            reflectionQuestion = "What faithful next step can you take this week?"
        )
    )

    fun getLesson(day: Int): Lesson? {
        return lessons.find { it.day == day }
    }
}