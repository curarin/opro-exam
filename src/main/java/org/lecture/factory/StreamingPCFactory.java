package org.lecture.factory;

import org.lecture.computer.Computer;
import org.lecture.computer.StreamingPC;

/**
 * Creates a Streaming PC
 */
public class StreamingPCFactory implements ComputerFactory {
    @Override
    public Computer buildComputer() {
        return new StreamingPC();
    }
}
