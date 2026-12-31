package io.github.jfluu.cle.components.sn74xx;

import io.github.jfluu.cle.components.Component;
import io.github.jfluu.cle.interconnect.Pin;

public abstract class QuadLogicAlt extends Component {
    protected static final double VI_HIGH = 2;
    protected static final double VI_LOW = 0.8;
    protected static final double VO_HIGH = 3.4;
    protected static final double VO_LOW = 0.2;

    public QuadLogicAlt() {
        this.pins = new Pin[]{
                new Pin(Pin.PinType.OUTPUT, "1Y", this),
                new Pin(Pin.PinType.INPUT, "1A", this),
                new Pin(Pin.PinType.INPUT, "1B", this),
                new Pin(Pin.PinType.OUTPUT, "2Y", this),
                new Pin(Pin.PinType.INPUT, "2A", this),
                new Pin(Pin.PinType.INPUT, "2B", this),
                new Pin(Pin.PinType.POWER_INPUT, "GND", this),
                new Pin(Pin.PinType.INPUT, "3A", this),
                new Pin(Pin.PinType.INPUT, "3B", this),
                new Pin(Pin.PinType.OUTPUT, "3Y", this),
                new Pin(Pin.PinType.INPUT, "4A", this),
                new Pin(Pin.PinType.INPUT, "4B", this),
                new Pin(Pin.PinType.OUTPUT, "4Y", this),
                new Pin(Pin.PinType.POWER_INPUT, "Vcc", this),
        };
    }

    protected abstract double calculate(Pin pinA, Pin pinB);

    @Override
    public void tick() {
        pins[0].drive(calculate(pins[1], pins[2]));
        pins[3].drive(calculate(pins[4], pins[5]));
        pins[9].drive(calculate(pins[7], pins[8]));
        pins[12].drive(calculate(pins[10], pins[11]));
    }
}
