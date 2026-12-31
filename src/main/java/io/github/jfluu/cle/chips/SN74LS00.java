package io.github.jfluu.cle.chips;

import io.github.jfluu.cle.interconnect.Pin;
import io.github.jfluu.cle.interconnect.Pin.PinType;

public class SN74LS00 extends Chip {
    private static final double VI_HIGH = 2;
    private static final double VI_LOW = 0.8;
    private static final double VO_HIGH = 3.4;
    private static final double VO_LOW = 0.2;
    private final String name;
    private Pin[] pins;

    public SN74LS00() {
        this("SN74LS00_%d".formatted(CLASS_COUNTER.getAndIncrement()));
    }

    public SN74LS00(String name) {
        this.name = name;
        this.pins = new Pin[]{
                new Pin(PinType.INPUT, "1A", this),
                new Pin(PinType.INPUT, "1B", this),
                new Pin(PinType.OUTPUT, "1Y", this),
                new Pin(PinType.INPUT, "2A", this),
                new Pin(PinType.INPUT, "2B", this),
                new Pin(PinType.OUTPUT, "2Y", this),
                new Pin(PinType.POWER_INPUT, "GND", this),
                new Pin(PinType.OUTPUT, "3Y", this),
                new Pin(PinType.INPUT, "3B", this),
                new Pin(PinType.INPUT, "3A", this),
                new Pin(PinType.OUTPUT, "4Y", this),
                new Pin(PinType.INPUT, "4B", this),
                new Pin(PinType.INPUT, "4A", this),
                new Pin(PinType.POWER_INPUT, "Vcc", this),
        };
    }

    public Pin getPin(int i) {
        return pins[i];
    }

    private double nand(Pin pinA, Pin pinB) {
        double a = pinA.read();
        double b = pinB.read();

        boolean a_high = VI_HIGH <= a && a <= 5;
        boolean a_low = 0 <= a && a <= VI_LOW;

        boolean b_high = VI_HIGH <= b && b <= 5;
        boolean b_low = 0 <= b && b <= VI_LOW;

        if (!(a_high || a_low || b_high || b_low)) return 0;

        if (a_high && b_high) return VO_LOW;
        else return VO_HIGH;
    }

    public void tick() {
        pins[2].drive(nand(pins[0], pins[1]));
        pins[5].drive(nand(pins[3], pins[4]));
        pins[7].drive(nand(pins[9], pins[8]));
        pins[10].drive(nand(pins[12], pins[11]));
    }

    public String toString() {
        return name;
    }
}
