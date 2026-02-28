package com.example.swayamlakshmi;

public class ChatMessage {
    private String message;
    private String userId;

    public ChatMessage() {}

    public ChatMessage(String message, String userId) {
        this.message = message;
        this.userId = userId;
    }

    public String getMessage() { return message; }
    public String getUserId() { return userId; }
}
