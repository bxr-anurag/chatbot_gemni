package com.example.chatbot

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content
import kotlinx.coroutines.launch

class ChatBotVM : ViewModel() {
    val list by lazy {
        mutableStateListOf<ChatData>()
    }
    private val genAI by lazy {
        GenerativeModel(
            modelName = "gemini-1.5-flash",
            apiKey = "AIzaSyDC5XUl4DQS7Bm1GG0_uvE9vO7b5HPGbU8"
        )
    }

    fun sendMessage(message: String) = viewModelScope.launch {

        // Add user message to chat history
        list.add(ChatData(message, ChatRoleEnum.USER.role))

        val chat = genAI.startChat()

        // Send user's message to the model and get the response
        chat.sendMessage(
            content(ChatRoleEnum.USER.role) { text(message) }
        ).text.let {
            list.add(ChatData(it.toString(), ChatRoleEnum.MODEL.role))
        }
    }
}