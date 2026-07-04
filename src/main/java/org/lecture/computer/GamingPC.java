package org.lecture.computer;

import org.lecture.components.*;

public class GamingPC extends Computer {
    public GamingPC() {
        super(new Mainboard(), new CPU(), new RAM(), new RAM(), new SSD(), new GPU(), new Cooler());
    }

}
