package com.example.designpatterns.behavioral.mediator.controller;

import com.example.designpatterns.behavioral.mediator.dto.SendMessageRequest;
import com.example.designpatterns.behavioral.mediator.model.ChatMessage;
import com.example.designpatterns.behavioral.mediator.model.ChatRoom;
import com.example.designpatterns.behavioral.mediator.service.ChatMediatorService;
import com.example.designpatterns.common.response.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/mediator/chat")
@Tag(name = "Mediator - Chat Room", description = "Participant-to-participant coordination via Mediator pattern")
public class ChatController {
    private final ChatMediatorService service;
    public ChatController(ChatMediatorService service) { this.service = service; }

    @PostMapping("/rooms")
    @Operation(summary = "Create a new chat room")
    public ResponseEntity<ApiResponse<ChatRoom>> createRoom(@RequestBody Map<String, String> body) {
        return ResponseEntity.ok(ApiResponse.ok("Room created", service.createRoom(body.get("name"), body.get("topic"))));
    }

    @GetMapping("/rooms")
    @Operation(summary = "List all chat rooms")
    public ResponseEntity<ApiResponse<List<ChatRoom>>> listRooms() {
        return ResponseEntity.ok(ApiResponse.ok(service.findAllRooms()));
    }

    @PostMapping("/rooms/{roomId}/messages")
    @Operation(summary = "Send a message through the mediator to a room")
    public ResponseEntity<ApiResponse<ChatMessage>> sendMessage(@PathVariable Long roomId, @Valid @RequestBody SendMessageRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Message sent via mediator", service.sendMessage(roomId, request)));
    }

    @GetMapping("/rooms/{roomId}/messages")
    @Operation(summary = "Get all messages in a room")
    public ResponseEntity<ApiResponse<List<ChatMessage>>> getMessages(@PathVariable Long roomId) {
        return ResponseEntity.ok(ApiResponse.ok(service.getMessages(roomId)));
    }
}
