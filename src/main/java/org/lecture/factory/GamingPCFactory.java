package org.lecture.factory;

import org.lecture.computer.Computer;
import org.lecture.computer.GamingPC;

public class GamingPCFactory  implements ComputerFactory {
    @Override
    public Computer buildComputer() {
        return new GamingPC();
    }
}
