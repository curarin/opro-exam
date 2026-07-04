package org.lecture;

import lombok.extern.log4j.Log4j2;
import org.lecture.computer.ComputerType;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

@Log4j2
public class FileReader {

    /**
     * reads the given file in the resource folder and converts it into a map of orders
     * example:
     * GAMINGPC,15
     * OFFICEPC,10
     *
     * @param fileName the csv file to read (e.g. "order.csv")
     * @return The type and the associated amount
     */
    public static Map<ComputerType, Integer> readFile(String fileName) {
        Path p = Paths.get("src/main/resources", fileName);
        Map<ComputerType, Integer> result = new HashMap<>();
        try {
            if (p.toFile().exists()) {
                var allLines = Files.readAllLines(p);
                allLines.removeFirst();
                for (String line : allLines) {
                    String[] split = line.split(",");
                    ComputerType type = ComputerType.valueOf(split[0]);
                    int amount = Integer.parseInt(split[1]);
                    result.put(type, amount);
                }
            } else {
                log.atWarn().log("File does not exist {}", p.toAbsolutePath());
                System.err.println("File does not exist " + p.toAbsolutePath());
            }
        } catch (IOException e) {
            log.atError().log("IOException {}", e.getMessage());
        }
        return result;
    }
}
