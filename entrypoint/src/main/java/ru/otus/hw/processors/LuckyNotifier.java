package ru.otus.hw.processors;

import org.springframework.integration.annotation.Gateway;
import org.springframework.integration.annotation.MessagingGateway;

@MessagingGateway
public interface LuckyNotifier {

    @Gateway(requestChannel = "lucky.input")
    String send(String value);
}
