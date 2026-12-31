package io.github.jfluu.cle.chips;

import io.github.jfluu.cle.interconnect.Pin;

import java.util.concurrent.atomic.AtomicLong;

public class Chip {
    protected static final AtomicLong CLASS_COUNTER = new AtomicLong(1);
    protected final String name;
    protected Pin[] pins;

    public Chip() {
        this("U%d".formatted(CLASS_COUNTER.getAndIncrement()));
    }

    public Chip(String name) {
        this.name = name;
    }

    public void tick() {
    }

    public Pin getPin(int i) {
        return pins[i];
    }

    public String toString() {
        return name;
    }
}
