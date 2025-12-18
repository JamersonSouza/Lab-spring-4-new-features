package tech.jamersondev.lab_spring_new_features.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import tech.jamersondev.lab_spring_new_features.interfaces.MessageService;

@RestController
@RequestMapping("/api/message")
public class MessageController {

    private MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    @GetMapping(version = "1")
    public ResponseEntity<Void> sendMessage(@RequestParam("to") String to, @RequestParam("message") String message){
        this.messageService.send(to, message);
        return ResponseEntity.ok().build();
    }

    @GetMapping(version = "2")
    public ResponseEntity<String> responseMessage(){
        return ResponseEntity.ok().body("Versão 2 da api ");
    }
}
