package org.lecture.factory;

import org.lecture.computer.Computer;

/**
 * Interface for computers - returns a Computer Object
 * needs to be implemented by subclasses
 */
public interface ComputerFactory {
    public Computer buildComputer();
}
