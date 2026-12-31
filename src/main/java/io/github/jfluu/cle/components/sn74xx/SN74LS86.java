package io.github.jfluu.cle.components.sn74xx;

import io.github.jfluu.cle.interconnect.Pin;

public class SN74LS86 extends QuadLogic {
    @Override
    protected Pin.PinValue calculate(Pin pinA, Pin pinB) {
        double a = pinA.read();
        double b = pinB.read();

        boolean a_high = VI_HIGH <= a && a <= VI_MAX;
        boolean a_low = VI_MIN <= a && a <= VI_LOW;

        boolean b_high = VI_HIGH <= b && b <= VI_MAX;
        boolean b_low = VI_MIN <= b && b <= VI_LOW;

        if (a_low && b_low) return new Pin.PinValue(VO_LOW, Pin.PinState.DRIVING);
        else if (a_high && b_high) return new Pin.PinValue(VO_LOW, Pin.PinState.DRIVING);
        else if (a_high || b_high) return new Pin.PinValue(VO_HIGH, Pin.PinState.DRIVING);
        else return new Pin.PinValue(0, Pin.PinState.UNDEFINED);
    }
}
