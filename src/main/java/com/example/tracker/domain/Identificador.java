package com.example.tracker.domain;

import java.util.UUID;

public class Identificador {

    private final UUID id;

    public Identificador() {
        id = UUID.randomUUID();
    }
    public UUID getId() {
        return id;
    }
}
