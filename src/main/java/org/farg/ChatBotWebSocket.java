package org.farg;

import jakarta.inject.Inject;
import io.smallrye.mutiny.Multi;
import io.quarkus.websockets.next.OnTextMessage;
import io.quarkus.websockets.next.WebSocket;


@WebSocket(path = "/ws/stream")
public class ChatBotWebSocket {

    @Inject
    ChatBotServer chatBotServer;

    @OnTextMessage
    public Multi<String> onTextMessage(String question) {
        return chatBotServer.chatChunks(question);
    }
    
}
