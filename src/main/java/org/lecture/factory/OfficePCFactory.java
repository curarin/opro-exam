package org.lecture.factory;

import org.lecture.computer.Computer;
import org.lecture.computer.OfficePC;

/**
 * Creates an Office PC
 */
public class OfficePCFactory implements ComputerFactory {
    @Override
    public Computer buildComputer() {
        return new OfficePC();
    }
}
