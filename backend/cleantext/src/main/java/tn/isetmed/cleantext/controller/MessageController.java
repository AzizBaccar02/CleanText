package tn.isetmed.cleantext.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import tn.isetmed.cleantext.dto.MessageDto;
import tn.isetmed.cleantext.dto.SendMessageRequest;
import tn.isetmed.cleantext.service.ConversationService;
import tn.isetmed.cleantext.service.MessageService;
import tn.isetmed.cleantext.service.RoomService;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/messages")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class MessageController {

    private final MessageService messageService;
    private final RoomService roomService;
    private final ConversationService conversationService;

    @GetMapping("/room/{roomId}")
    public List<MessageDto> getRoomMessages(@PathVariable Long roomId) {
        var room = roomService.getRoomById(roomId);
        return messageService.getMessagesByRoom(room);
    }

    @PostMapping("/room/{roomId}")
    public MessageDto sendToRoom(@PathVariable Long roomId,
                                 @RequestBody SendMessageRequest request) {
        var room = roomService.getRoomById(roomId);
        return messageService.sendMessageToRoom(room, request);
    }

    @GetMapping("/conversation/{convId}")
    public List<MessageDto> getConversationMessages(@PathVariable Long convId) {
        var conv = conversationService.getById(convId);
        return messageService.getMessagesByConversation(conv);
    }

    @PostMapping("/conversation/{convId}")
    public MessageDto sendToConversation(@PathVariable Long convId,
                                         @RequestBody SendMessageRequest request) {
        var conv = conversationService.getById(convId);
        return messageService.sendMessageToConversation(conv, request);
    }

    ///// VOICE PART /////////

    @PostMapping("/room/{roomId}/voice")
    public MessageDto sendVoiceToRoom(@PathVariable Long roomId,
                                      @RequestParam("file") MultipartFile file) throws IOException{
        var room = roomService.getRoomById(roomId);
        return messageService.sendVoiceMessageToRoom(room, file);
    }

    @PostMapping("/conversation/{convId}/voice")
    public MessageDto sendVoiceToConversation(@PathVariable Long convId,
                                              @RequestParam("file") MultipartFile file) throws IOException{
        var conv = conversationService.getById(convId);
        return messageService.sendVoiceMessageToConversation(conv, file);
    }
}
