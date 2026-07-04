package org.lecture.computer;

import org.lecture.components.*;

public class HomeServer extends Computer {
    public HomeServer() {
        super(new Mainboard(), new CPU(), new RAM(), new RAM(), new RAM(), new RAM(), new SSD(), new SSD(), new SSD(), new SSD(), new Cooler());
    }
}
