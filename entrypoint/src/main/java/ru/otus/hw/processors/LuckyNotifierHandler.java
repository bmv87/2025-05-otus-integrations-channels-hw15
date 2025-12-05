package ru.otus.hw.processors;

import lombok.RequiredArgsConstructor;
import org.springframework.integration.core.GenericHandler;
import org.springframework.messaging.MessageHeaders;
import org.springframework.stereotype.Component;
import ru.otus.hw.models.Wallet;

@Component
@RequiredArgsConstructor
public class LuckyNotifierHandler implements GenericHandler<Wallet> {

    private final LuckyNotifier luckyNotifier;

    @Override
    public Object handle(Wallet payload, MessageHeaders headers) {
        luckyNotifier.send(String.format("%s is new lucky!!!!!!!!", payload.getOwner()));
        return payload;
    }
}
