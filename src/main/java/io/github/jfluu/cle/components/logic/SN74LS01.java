package io.github.jfluu.cle.components.logic;

import io.github.jfluu.cle.components.Component;
import io.github.jfluu.cle.interconnect.Pin;
import io.github.jfluu.cle.interconnect.Pin.PinType;

public class SN74LS01 extends Component {
    private static final double VI_HIGH = 2;
    private static final double VI_LOW = 0.8;
    private static final double VO_LOW = 0.2;

    public SN74LS01() {
        this.pins = new Pin[]{
                new Pin(PinType.INPUT, "1A", this),
                new Pin(PinType.INPUT, "1B", this),
                new Pin(PinType.OPEN_COLLECTOR, "1Y", this),
                new Pin(PinType.INPUT, "2A", this),
                new Pin(PinType.INPUT, "2B", this),
                new Pin(PinType.OPEN_COLLECTOR, "2Y", this),
                new Pin(PinType.POWER_INPUT, "GND", this),
                new Pin(PinType.OPEN_COLLECTOR, "3Y", this),
                new Pin(PinType.INPUT, "3B", this),
                new Pin(PinType.INPUT, "3A", this),
                new Pin(PinType.OPEN_COLLECTOR, "4Y", this),
                new Pin(PinType.INPUT, "4B", this),
                new Pin(PinType.INPUT, "4A", this),
                new Pin(PinType.POWER_INPUT, "Vcc", this),
        };
    }

    private Pin.PinValue nand(Pin pinA, Pin pinB) {
        double a = pinA.read();
        double b = pinB.read();

        boolean a_high = VI_HIGH <= a && a <= 5;
        boolean a_low = 0 <= a && a <= VI_LOW;

        boolean b_high = VI_HIGH <= b && b <= 5;
        boolean b_low = 0 <= b && b <= VI_LOW;

        if (a_high && b_high) return new Pin.Voltage(VO_LOW);
        else if (a_low || b_low) return new Pin.PinStateValue(Pin.PinState.FLOATING);
        else return new Pin.Voltage(0);
    }

    @Override
    public void tick() {
        pins[2].drive(nand(pins[0], pins[1]));
        pins[5].drive(nand(pins[3], pins[4]));
        pins[7].drive(nand(pins[9], pins[8]));
        pins[10].drive(nand(pins[12], pins[11]));
    }
}
