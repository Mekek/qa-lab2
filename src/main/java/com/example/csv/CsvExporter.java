package com.example.csv;

import com.example.math.MathFunction;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class CsvExporter {

    public static void export(MathFunction function,
                              double start,
                              double end,
                              double step,
                              String filename) {

        Path path = Paths.get(filename).getParent();
        if (path != null) {
            try {
                Files.createDirectories(path);
            } catch (IOException e) {
                throw new RuntimeException("Failed to create directory: " + path, e);
            }
        }

        try (FileWriter writer = new FileWriter(filename)) {

            writer.write("x,result\n");

            for (double x = start; x <= end; x += step) {
                double result = function.calculate(x);
                writer.write(x + "," + result + "\n");
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}