package io.github.jfluu.cle.interconnect;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;

public class Net {
    private static final AtomicLong CLASS_COUNTER = new AtomicLong(1);
    private final String name;
    private ArrayList<Pin> members = new ArrayList<>();
    private double voltage;

    public Net() {
        this.name = "Net_%d".formatted(CLASS_COUNTER.getAndIncrement());
    }

    public Net(String name) {
        this.name = name;
    }

    public void connect(Pin pin) {
        members.add(pin);
    }

    public void drive(Pin member, double voltage) {
        for (Pin m : members) {
            if (m != member && m.isDriving()) throw new RuntimeException(
                    """
                            Multiple pins cannot drive a net
                            Offending pin: %s
                            """.formatted(m.toString())
            );
        }
        this.voltage = voltage;
    }

    public double read() {
        return voltage;
    }

    public String toString() {
        return name;
    }
}
