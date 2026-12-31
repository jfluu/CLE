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
        if (val instanceof Voltage(double voltage)) {
            if (type == PinType.INPUT || type == PinType.POWER_INPUT) {
                throw new RuntimeException("Cannot drive input pin %s".formatted(this.toString()));
            }
            driving = true;
            if (net != null) net.drive(this, voltage);
        } else if (val instanceof PinStateValue(PinState state)) {
            if (state == PinState.FLOATING) driving = false;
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
        FLOATING
    }

    public sealed interface PinValue permits Voltage, PinStateValue {
    }

    public record Voltage(double voltage) implements PinValue {
    }

    public record PinStateValue(PinState state) implements PinValue {
    }
}
