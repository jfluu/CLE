package io.github.jfluu.cle.examples;

import io.github.jfluu.cle.components.Component;
import io.github.jfluu.cle.components.logic.SN74LS08;
import io.github.jfluu.cle.components.logic.SN74LS32;
import io.github.jfluu.cle.components.logic.SN74LS86;
import io.github.jfluu.cle.interconnect.Net;

public class FullAdder {
    private static final double HIGH = 3.4;
    private static final double LOW = 0.2;
    Net[] nets;
    Component[] components;

    public void init() {
        nets = new Net[]{
                new Net("A"),
                new Net("B"),
                new Net("Cin"),
                new Net(), new Net(), new Net(),
                new Net("Y"),
                new Net("Cout")
        };
        components = new Component[]{
                new SN74LS86(),
                new SN74LS08(),
                new SN74LS32()
        };

        // Net3 = Net0{A} ^ Net1{B}: Component0
        components[0].connectPin(0, nets[0]);
        components[0].connectPin(1, nets[1]);
        components[0].connectPin(2, nets[3]);

        // Net6{Y} = Net3 ^ Net2{Cin}: Component0
        components[0].connectPin(3, nets[3]);
        components[0].connectPin(4, nets[2]);
        components[0].connectPin(5, nets[6]);

        // Net4 = Net2{Cin} & Net3: Component1
        components[1].connectPin(0, nets[2]);
        components[1].connectPin(1, nets[3]);
        components[1].connectPin(2, nets[4]);

        // Net5 = Net0{A} & Net1{B}: Component1
        components[1].connectPin(3, nets[0]);
        components[1].connectPin(4, nets[1]);
        components[1].connectPin(5, nets[5]);

        // Net7{Cout} = Net4 | Net5: Component2
        components[2].connectPin(0, nets[4]);
        components[2].connectPin(1, nets[5]);
        components[2].connectPin(2, nets[7]);
    }

    private void setInputs(double A, double B, double Cin) {
        nets[0].drive(null, A);
        nets[1].drive(null, B);
        nets[2].drive(null, Cin);
    }

    private void printOutputs() {
        double A = nets[0].read();
        double B = nets[1].read();
        double Cin = nets[2].read();

        double Y = nets[6].read();
        double Cout = nets[7].read();

        System.out.printf("%f + %f; %f = %f; %f%n", A, B, Cin, Y, Cout);
    }

    private void tick() {
        for (Component component : components) {
            component.tick();
        }
    }

    public void run() {
        tick();
        printOutputs();

        setInputs(LOW, LOW, LOW);
        tick();
        printOutputs();

        setInputs(HIGH, LOW, LOW);
        tick();
        printOutputs();

        setInputs(LOW, HIGH, LOW);
        tick();
        printOutputs();

        setInputs(HIGH, HIGH, LOW);
        tick();
        printOutputs();

        setInputs(LOW, LOW, HIGH);
        tick();
        printOutputs();

        setInputs(HIGH, LOW, HIGH);
        tick();
        printOutputs();

        setInputs(LOW, HIGH, HIGH);
        tick();
        printOutputs();

        setInputs(HIGH, HIGH, HIGH);
        tick();
        printOutputs();
    }
}
