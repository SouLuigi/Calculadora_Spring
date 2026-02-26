package com.example.CalculadoraSpring;

import static org.apache.tomcat.util.http.parser.HttpParser.isNumeric;

public class NumberConverter {
    public static Double convertToDouble(String strNumber) {
        if (strNumber == null)
            return 0d;
        String number = strNumber.replaceAll(",", ".");
        if (isNumeric(Integer.parseInt(number)))
            return Double.parseDouble(number);
        return 0d;
    }
}
