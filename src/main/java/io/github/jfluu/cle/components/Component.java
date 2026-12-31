package io.github.jfluu.cle.components;

import io.github.jfluu.cle.interconnect.Net;
import io.github.jfluu.cle.interconnect.Pin;

import java.util.concurrent.atomic.AtomicLong;

public abstract class Component {
    protected static final AtomicLong CLASS_COUNTER = new AtomicLong(1);
    protected final String name;
    protected Pin[] pins;

    public Component() {
        this("U%d".formatted(CLASS_COUNTER.getAndIncrement()));
    }

    public Component(String name) {
        this.name = name;
    }

    public abstract void tick();

    public void connectPin(int i, Net net) {
        pins[i].connect(net);
    }

    public Pin getPin(int i) {
        return pins[i];
    }

    public String toString() {
        return name;
    }
}
