package io.github.jfluu.cle.components.sn74xx;

import io.github.jfluu.cle.interconnect.Pin;

public class SN74LS86 extends QuadLogic {
    @Override
    protected double calculate(Pin pinA, Pin pinB) {
        double a = pinA.read();
        double b = pinB.read();

        boolean a_high = VI_HIGH <= a && a <= VI_MAX;
        boolean a_low = VI_MIN <= a && a <= VI_LOW;

        boolean b_high = VI_HIGH <= b && b <= VI_MAX;
        boolean b_low = VI_MIN <= b && b <= VI_LOW;

        if (a_low && b_low) return VO_LOW;
        else if (a_high && b_high) return VO_LOW;
        else if (a_high || b_high) return VO_HIGH;
        else return 0;
    }
}
