package org.javaRoad.lesson031_resource_classes.hw1;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;


/**
 * Задание 1. Чтение данных через System.in
 * Реализуй программу, которая получает из консоли одну строку с четырьмя значениями через пробел:
 * 25 178.5 true Привет
 * Программа должна:
 * 1. Считать данные из System.in.
 * 2. Преобразовать прочитанную последовательность байтов в String.
 * 3. Разделить строку на отдельные значения.
 * 4. Преобразовать значения в соответствующие типы:
 * - int;
 * - double;
 * - boolean;
 * - String.
 * 5. Вывести полученные значения и их типы.
 * Ограничения:
 * - Не использовать Scanner и BufferedReader.
 * - Для чтения использовать InputStream.
 * - Для преобразования байтов в строку воспользоваться конструктором String, принимающим byte[].
 * - Предусмотреть ситуацию, когда ввод завершился или данные отсутствуют.
 */

public class Main {
    public static void main(String[] args) {
        String sentence = null;

        System.out.println("Enter four arguments (String/int/double/boolean) separated with space:");
        try {
            sentence = readInputStream();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        if (sentence == null || sentence.isBlank()) {
            System.out.println("No sentence found");
            return;
        }

        if (sentence.split("(?U)\\s+").length != 4) {
            System.out.println("Amount of arguments must be 4 values");
            return;
        }

        System.out.println(sentence);
        String[] values = sentence.split("(?U)\\s+");
        int[] numbers = getIntValues(values);
        double[]doubleNumbers = getDoubleValues(values);
        boolean[] booleanValues = getBooleanValues(values);
        String[] stringValues = getStringValues(values);

        System.out.println("ints " + Arrays.toString(numbers));
        System.out.println("doubles " + Arrays.toString(doubleNumbers));
        System.out.println("booleans " + Arrays.toString(booleanValues));
        System.out.println("strings " + Arrays.toString(stringValues));
    }

    public static String readInputStream() throws IOException {
        byte[] inputData = new byte[10];
        int symbolCode;
        int i = 0;
        while ((symbolCode = System.in.read()) != -1) {
            if (i == inputData.length) {
                inputData = increaseArrayLength(inputData);
            }
            inputData[i++] = (byte)symbolCode;
        }
        return new String(inputData,0, i, StandardCharsets.UTF_8).strip();
    }

    private static byte[] increaseArrayLength(byte[] array) {
        return Arrays.copyOf(array, array.length + 5);
    }

    private static int[] getIntValues(String[] array) {
        int[] values = new int[array.length];
        int i = 0;
        for (String s : array) {
            if (s.matches("-?\\d+")) {
                values[i++] = Integer.parseInt(s);
            }
        }

        return i != 0 ? Arrays.copyOfRange(values, 0, i) : null;
    }

    private static double[] getDoubleValues(String[] array) {
        double[] values = new double[array.length];
        int i = 0;
        for (String s : array) {
            if (s.matches("-?\\d+\\.\\d+")) {
                values[i++] = Double.parseDouble(s);
            }
        }

        return i != 0 ? Arrays.copyOfRange(values, 0, i) : null;
    }

    private static boolean[] getBooleanValues(String[] array) {
        boolean[] values = new boolean[array.length];
        int i = 0;
        for (String s : array) {
            if (s.equalsIgnoreCase("true")) {
                values[i++] = true;
            }
            if (s.equalsIgnoreCase("false")) {
                values[i++] = false;
            }
        }

        return i != 0 ? Arrays.copyOfRange(values, 0, i) : null;
    }

    private static String[] getStringValues(String[] array) {
        String[] values = new String[array.length];
        int i = 0;
        for (String s : array) {
            if (s.matches("[A-Za-zА-ЯЁа-яё]+")) {
                values[i++] = s;
            }
        }
        return i != 0 ? Arrays.copyOfRange(values, 0, i) : null;
    }
}
