package org.farg;

public class ChatResponse {
    private final String message;
    private final String received_data;

    public ChatResponse(String message, String received_data) {
        this.message = message;
        this.received_data = received_data;
    }

    // Getters
    public String getMessage() {
        return message;
    }

    public String getReceived_data() {
        return received_data;
    }
}