package ru.otus.hw.models;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Wallet {

    private long id;

    private String owner;

    private Long money;
}
