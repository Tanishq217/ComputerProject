package org.example.computer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Computer {

    private final Cpu cpu;
    private final Ram ram;
    private final Storage storage;

    @Autowired
    public Computer(Cpu cpu, Ram ram, Storage storage) {
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;
    }

    public void bootUp() {
        cpu.start();
        ram.load();
        storage.mount();
        System.out.println("Computer is ready to use!");
    }
}