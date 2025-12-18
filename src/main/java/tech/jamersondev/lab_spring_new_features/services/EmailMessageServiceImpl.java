package tech.jamersondev.lab_spring_new_features.services;

import tech.jamersondev.lab_spring_new_features.interfaces.MessageService;

public class EmailMessageServiceImpl implements MessageService {
    @Override
    public void send(String to, String message) {
        System.out.println(String.format("Sending message e-mail to %s with content: %s", to, message));
    }
}
