package com.converted.anythingllm

data class ChatMessage(
    val id: String,
    val sender: String,
    val text: String,
    val timestamp: Long = System.currentTimeMillis()
)

object AppLogic {
    fun createWelcomeMessage(): ChatMessage {
        return ChatMessage(
            id = "1",
            sender = "AI",
            text = "مرحباً بك في AnythingLLM، نظام الذكاء الاصطناعي المحلي الخاص بك."
        )
    }

    fun processUserQuery(query: String): String {
        if (query.isBlank()) return "يرجى إدخال نص صالح."
        return "تم استلام استفسارك حول: \"$query\". جاري المعالجة محلياً..."
    }
}