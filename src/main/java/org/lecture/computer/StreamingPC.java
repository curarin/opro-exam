package org.lecture.computer;

import org.lecture.components.*;

public class StreamingPC extends Computer {
    public StreamingPC() {
        super(new Mainboard(), new CPU(), new RAM(), new RAM(), new SSD(), new SSD(), new GPU(), new Cooler());
    }
}
