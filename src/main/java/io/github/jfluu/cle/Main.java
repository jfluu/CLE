package io.github.jfluu.cle;

import io.github.jfluu.cle.chips.SN74LS00;
import io.github.jfluu.cle.interconnect.Net;

public class Main {
    static void main() {
        SN74LS00 _1 = new SN74LS00();
        Net net1 = new Net();
        Net net2 = new Net();

        _1.getPin(0).connect(net1);
        _1.getPin(1).connect(net1);
        _1.getPin(2).connect(net2);

        net1.drive(null, 0.2);
        _1.tick();
        System.out.printf("0.2 ~& 0.2 = %f%n", net2.read());

        net1.drive(null, 3.4);
        _1.tick();
        System.out.printf("3.4 ~& 3.4 = %f%n", net2.read());
    }
}
