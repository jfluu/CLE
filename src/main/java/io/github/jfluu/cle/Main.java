package io.github.jfluu.cle;

import io.github.jfluu.cle.components.logic.SN74LS00;
import io.github.jfluu.cle.interconnect.Net;

public class Main {
    static void main() {
        SN74LS00 _1 = new SN74LS00();
        Net net1 = new Net();
        Net net2 = new Net();
        Net net3 = new Net();

        _1.connectPin(0, net1);
        _1.connectPin(1, net1);
        _1.connectPin(2, net2);

        net1.drive(null, 0.2);
        _1.tick();
        System.out.printf("0.2 ~& 0.2 = %f%n", net2.read());

        net1.drive(null, 3.4);
        _1.tick();
        System.out.printf("3.4 ~& 3.4 = %f%n", net2.read());

        _1.connectPin(3, net2);
        _1.connectPin(4, net2);
        _1.connectPin(5, net3);

        _1.tick();
        System.out.printf("3.4 & 3.4 = %f%n", net3.read());

        net1.drive(null, 0.2);
        _1.tick();
        System.out.printf("0.2 ~& 0.2 = %f%n", net3.read());
    }
}
