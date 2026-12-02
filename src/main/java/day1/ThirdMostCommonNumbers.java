package day1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

public class ThirdMostCommonNumbers {
    public static void main(String[] args) throws IOException {
        List<String> lines = Files.readAllLines(Path.of("src/main/java/day1/day1.txt"));

        int[] arr = new int[1000];
        for (String line : lines) {
            int num = Integer.parseInt(line);
            arr[num]++;
        }

        int[] threeLeastOftenNumbers = getThreeLeastOftenNumbers(arr);
        int[] threeMostOftenNumbers = getThreeMostOftenNumbers(arr);

        int productOfLeastNumbers = 1;
        for (int j : threeLeastOftenNumbers) {
            productOfLeastNumbers *= j;
        }

        int productOfMostNumbers = 1;
        for (int j : threeMostOftenNumbers) {
            productOfMostNumbers *= j;
        }

        System.out.println(productOfLeastNumbers);
        System.out.println(productOfMostNumbers);
    }

    private static int[] getThreeLeastOftenNumbers(int[] data) {
        int[] arr = Arrays.copyOf(data, data.length);
        int[] threeLestOftenNumbers = new int[3];
        for (int j = 0; j < 3; j++) {
            int min = 1000;
            int index = 0;
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] <= 0) {
                    continue;
                }
                if (arr[i] < min) {
                    min = arr[i];
                    index = i;
                }
            }
            threeLestOftenNumbers[j] = index;
            arr[index] = 0;
        }
        return threeLestOftenNumbers;
    }

    private static int[] getThreeMostOftenNumbers(int[] data) {
        int[] arr = Arrays.copyOf(data, data.length);
        int[] threeMostOftenNumbers = new int[3];
        for (int j = 0; j < 3; j++) {
            int max = 0;
            int index = 0;
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] > max) {
                    max = arr[i];
                    index = i;
                }
            }
            threeMostOftenNumbers[j] = index;
            arr[index] = 0;
        }
        return threeMostOftenNumbers;
    }
}
