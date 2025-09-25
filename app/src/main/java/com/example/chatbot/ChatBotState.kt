package com.example.chatbot

sealed interface ChatBotState {
    data object Ideal : ChatBotState

    data object Loading : ChatBotState

    data class Success(val ChatData: String) : ChatBotState

    data class Error(val ChatError: String) : ChatBotState
}