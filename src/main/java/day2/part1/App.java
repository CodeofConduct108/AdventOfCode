package day2.part1;

import java.io.FileInputStream;
import java.io.IOException;

public class App {
    public static void main(String[] args) throws IOException {
        byte[] in;
        try (FileInputStream file = new FileInputStream("/home/schon/dev/adventofcode/src/main/java/day2/part1/file.txt")) {
            in = file.readAllBytes();
        }
        int[] color = new int[128];
        color['r'] = 1; color['o'] = 2; color['y'] = 3; color['g'] = 4; color['b'] = 5; color['v'] = 6;
        int current = 0;
        int total = 0;
        for (byte b : in) {
            int target = color[b & 127] - 1;
            if (target < 0) continue;
            total += (target - current + 5) % 6 + 1;
            current = target;
        }
        System.out.println(total);
    }
}
