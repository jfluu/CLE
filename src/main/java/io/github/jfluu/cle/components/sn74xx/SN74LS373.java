package io.github.jfluu.cle.components.sn74xx;

import io.github.jfluu.cle.components.Component;
import io.github.jfluu.cle.interconnect.Pin;

public class SN74LS373 extends Component {
    private static final double VI_HIGH = 2;
    private static final double VI_MAX = 5.5;
    private static final double VI_LOW = 0.8;
    private static final double VI_MIN = 0;
    private static final double VO_HIGH = 3.4;
    private static final double VO_LOW = 0.2;

    private final double[] latches;

    public SN74LS373() {
        latches = new double[8];
        this.pins = new Pin[]{
                new Pin(Pin.PinType.INPUT, "~OC", this),
                new Pin(Pin.PinType.OUTPUT, "1Q", this),
                new Pin(Pin.PinType.INPUT, "1D", this),
                new Pin(Pin.PinType.INPUT, "2D", this),
                new Pin(Pin.PinType.OUTPUT, "2Q", this),
                new Pin(Pin.PinType.OUTPUT, "3Q", this),
                new Pin(Pin.PinType.INPUT, "3D", this),
                new Pin(Pin.PinType.INPUT, "4D", this),
                new Pin(Pin.PinType.OUTPUT, "4Q", this),
                new Pin(Pin.PinType.POWER_INPUT, "GND", this),
                new Pin(Pin.PinType.INPUT, "LE", this),
                new Pin(Pin.PinType.OUTPUT, "5Q", this),
                new Pin(Pin.PinType.INPUT, "5D", this),
                new Pin(Pin.PinType.INPUT, "6D", this),
                new Pin(Pin.PinType.OUTPUT, "6Q", this),
                new Pin(Pin.PinType.OUTPUT, "7Q", this),
                new Pin(Pin.PinType.INPUT, "7D", this),
                new Pin(Pin.PinType.INPUT, "8D", this),
                new Pin(Pin.PinType.OUTPUT, "8Q", this),
                new Pin(Pin.PinType.POWER_INPUT, "Vcc", this),
        };
    }

    private Pin.PinValue calculate(Pin pinD, int i) {
        double oc = pins[0].read();
        double le = pins[10].read();
        double d = pinD.read();

        boolean oc_high = VI_HIGH <= oc && oc <= VI_MAX;
        boolean oc_low = VI_MIN <= oc && oc <= VI_LOW;

        boolean le_high = VI_HIGH <= le && le <= VI_MAX;

        boolean d_high = VI_HIGH <= d && d <= VI_MAX;
        boolean d_low = VI_MIN <= d && d <= VI_LOW;


        if (le_high) {
            if (d_high) latches[i] = VO_HIGH;
            else if (d_low) latches[i] = VO_LOW;
        }

        if (oc_high || !oc_low) return new Pin.PinValue(0, Pin.PinState.FLOATING);

        return new Pin.PinValue(latches[i], Pin.PinState.DRIVING);
    }

    @Override
    public void tick() {
        pins[1].drive(calculate(pins[2], 0));
        pins[4].drive(calculate(pins[3], 1));
        pins[5].drive(calculate(pins[6], 2));
        pins[8].drive(calculate(pins[7], 3));
        pins[11].drive(calculate(pins[12], 4));
        pins[14].drive(calculate(pins[13], 5));
        pins[15].drive(calculate(pins[16], 6));
        pins[18].drive(calculate(pins[17], 7));
    }
}
