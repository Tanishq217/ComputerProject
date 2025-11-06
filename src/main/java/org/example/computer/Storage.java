package org.example.computer;

import org.springframework.stereotype.Component;

@Component
public class Storage {

    public void mount() {
        System.out.println("Storage mounted...");
    }
}