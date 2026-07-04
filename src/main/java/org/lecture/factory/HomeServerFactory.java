package org.lecture.factory;

import org.lecture.computer.Computer;
import org.lecture.computer.HomeServer;

public class HomeServerFactory implements ComputerFactory {
    @Override
    public Computer buildComputer() {
        return new HomeServer();
    }
}
