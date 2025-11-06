package org.example.computer;

import org.springframework.stereotype.Component;

@Component
public class Cpu {

    public void start() {
        System.out.println("CPU started...");
    }
}