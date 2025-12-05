package ru.otus.hw.processors;

import lombok.extern.slf4j.Slf4j;
import org.springframework.integration.core.GenericTransformer;
import ru.otus.hw.models.Wallet;

@Slf4j
public class FirstWalletTransformer implements GenericTransformer<Wallet, Wallet> {

    @Override
    public Wallet transform(Wallet source) {
        source.setOwner("poor " + source.getOwner());
        return source;
    }
}
