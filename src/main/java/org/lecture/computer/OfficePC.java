package org.lecture.computer;

import org.lecture.components.*;

public class OfficePC extends Computer {
    public OfficePC() {
        super(new Mainboard(), new CPU(), new RAM(), new SSD(), new Cooler());
    }
}
