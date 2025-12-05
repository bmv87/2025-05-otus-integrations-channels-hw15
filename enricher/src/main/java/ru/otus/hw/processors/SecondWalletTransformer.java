package ru.otus.hw.processors;

import lombok.extern.slf4j.Slf4j;
import org.springframework.integration.core.GenericTransformer;
import ru.otus.hw.models.Wallet;

import java.util.Random;

@Slf4j
public class SecondWalletTransformer implements GenericTransformer<Wallet, Wallet> {

    private final Random random = new Random();

    @Override
    public Wallet transform(Wallet source) {
        source.setOwner(source.getOwner().replaceFirst("poor ", "rich "));
        source.setMoney(random.nextLong(1000));
        return source;
    }
}
