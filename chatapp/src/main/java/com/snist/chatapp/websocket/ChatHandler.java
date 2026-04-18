package com.snist.chatapp.websocket;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import com.snist.chatapp.service.XmlMessageService;

public class ChatHandler extends TextWebSocketHandler {

    private static List<WebSocketSession> sessions = new ArrayList<>();

    @Override
    public void afterConnectionEstablished(WebSocketSession session) {

        sessions.add(session);
        System.out.println("New user connected: " + session.getId());
    }

    @Override
    public void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {

    	ObjectMapper mapper = new ObjectMapper();

    	Map<String, String> json =
    	        mapper.readValue(message.getPayload(),
    	        new TypeReference<Map<String, String>>() {});

    	String sender = json.get("sender");
    	String text = json.get("text");

    	// Send BACK as JSON
    	Map<String, String> response = new HashMap<>();
    	response.put("sender", sender);
    	response.put("text", text);

    	String finalMsg = mapper.writeValueAsString(response);

    	for (WebSocketSession s : sessions) {
    	    if (s.isOpen()) {
    	        s.sendMessage(new TextMessage(finalMsg));
    	        }
    	}
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) {

        sessions.remove(session);
        System.out.println("User disconnected: " + session.getId());
    }
}