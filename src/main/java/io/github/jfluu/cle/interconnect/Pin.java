package io.github.jfluu.cle.interconnect;

import io.github.jfluu.cle.components.Component;

public class Pin {
    private final PinType type;
    private final Component owner;
    private final String name;
    private Net net;
    private boolean driving = false;

    public Pin(PinType type, String name, Component owner) {
        this.type = type;
        this.name = name;
        this.owner = owner;
    }

    public void connect(Net net) {
        this.net = net;
        net.connect(this);
    }

    public void drive(PinValue val) {
        if (type == PinType.INPUT || type == PinType.POWER_INPUT) {
            throw new RuntimeException("Cannot drive input pin %s".formatted(this.toString()));
        }
        if (val.state == PinState.DRIVING) {
            driving = true;
            if (net != null) net.drive(this, val.voltage);
        } else if (val.state == PinState.FLOATING) {
            driving = false;
        }
    }

    public double read() {
        if (type != PinType.INPUT && type != PinType.POWER_INPUT) {
            throw new RuntimeException("Cannot read output pin %s".formatted(this.toString()));
        }
        if (net != null) return net.read();
        else return 0;
    }

    public boolean isDriving() {
        return driving;
    }

    public PinType getType() {
        return type;
    }

    public String toString() {
        return "%s::%s".formatted(owner.toString(), name);
    }

    public enum PinType {
        INPUT,
        OUTPUT,
        BIDIRECTIONAL,
        TRISTATE,
        OPEN_COLLECTOR,
        OPEN_EMITTER,
        POWER_INPUT,
        POWER_OUTPUT,
    }

    public enum PinState {
        DRIVING,
        FLOATING,
        UNDEFINED
    }

    public record PinValue(double voltage, PinState state) {
    }
}
