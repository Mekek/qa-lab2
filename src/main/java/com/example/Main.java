package com.example;

import com.example.csv.CsvExporter;
import com.example.math.MathFunction;
import com.example.math.base.Ln;
import com.example.math.base.Sin;
import com.example.math.log.*;
import com.example.math.trig.*;
import com.example.system.*;

import java.util.LinkedHashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        double start = -5;
        double end = 5;
        double step = 0.1;
        String outputDir = "output";

        Sin sin = new Sin(1e-6);
        Ln ln = new Ln(1e-6);

        Cos cos = new Cos(sin);
        Cot cot = new Cot(sin, cos);
        Csc csc = new Csc(sin);
        Sec sec = new Sec(cos);

        TrigExpression trig =
                new TrigExpression(cot, csc, sec, cos);

        Log2 log2 = new Log2(ln);
        Log3 log3 = new Log3(ln);
        Log5 log5 = new Log5(ln);
        Log10 log10 = new Log10(ln);

        LogExpression log =
                new LogExpression(ln, log2, log3, log5, log10);

        FunctionSystem system =
                new FunctionSystem(trig, log);

        Map<String, MathFunction> functions = new LinkedHashMap<>();
        functions.put("sin", sin);
        functions.put("ln", ln);
        functions.put("cos", cos);
        functions.put("cot", cot);
        functions.put("csc", csc);
        functions.put("sec", sec);
        functions.put("log2", log2);
        functions.put("log3", log3);
        functions.put("log5", log5);
        functions.put("log10", log10);
        functions.put("trig_expression", trig);
        functions.put("log_expression", log);
        functions.put("function_system", system);

        for (Map.Entry<String, MathFunction> entry : functions.entrySet()) {
            String filename = outputDir + "/" + entry.getKey() + ".csv";
            CsvExporter.export(entry.getValue(), start, end, step, filename);
            System.out.println("Exported: " + filename);
        }
    }
}