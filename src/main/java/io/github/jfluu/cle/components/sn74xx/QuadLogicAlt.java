package io.github.jfluu.cle.components.sn74xx;

import io.github.jfluu.cle.components.Component;
import io.github.jfluu.cle.interconnect.Pin;

public abstract class QuadLogicAlt extends Component {
    protected static final double VI_HIGH = 2;
    protected static final double VI_MAX = 5.5;
    protected static final double VI_LOW = 0.8;
    protected static final double VI_MIN = 0;
    protected static final double VO_HIGH = 3.4;
    protected static final double VO_LOW = 0.2;

    protected static final int PIN_1A = 1;
    protected static final int PIN_1B = 2;
    protected static final int PIN_1Y = 0;
    protected static final int PIN_2A = 4;
    protected static final int PIN_2B = 5;
    protected static final int PIN_2Y = 3;
    protected static final int PIN_3A = 7;
    protected static final int PIN_3B = 8;
    protected static final int PIN_3Y = 9;
    protected static final int PIN_4A = 10;
    protected static final int PIN_4B = 11;
    protected static final int PIN_4Y = 12;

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

    protected abstract Pin.PinValue calculate(Pin pinA, Pin pinB);

    @Override
    public void tick() {
        pins[PIN_1Y].drive(calculate(pins[PIN_1A], pins[PIN_1B]));
        pins[PIN_2Y].drive(calculate(pins[PIN_2A], pins[PIN_2B]));
        pins[PIN_3Y].drive(calculate(pins[PIN_3A], pins[PIN_3B]));
        pins[PIN_4Y].drive(calculate(pins[PIN_4A], pins[PIN_4B]));
    }
}
