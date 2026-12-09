package day2.part2;

import java.io.FileInputStream;
import java.io.IOException;

public class App {
    public static void main(String[] args) throws IOException {
        byte[] in;
        try (FileInputStream file = new FileInputStream("/home/schon/dev/adventofcode/src/main/java/day2/part2/file.txt")) {
            in = file.readAllBytes();
        }
        int[] color = new int[128];
        color['r'] = 1; color['o'] = 2; color['y'] = 3; color['g'] = 4; color['b'] = 5; color['v'] = 6;
        int[] count = new int[6];
        int remaining = 0;
        for (byte b : in) {
            int c = color[b & 127] - 1;
            if (c < 0) continue;
            count[c]++;
            remaining++;
        }

        int current = 0;
        int total = 0;
        for (; remaining > 0; remaining--) {
            int d = 6;
            while (count[(current + d) % 6] == 0) d--;
            current = (current + d) % 6;
            count[current]--;
            total += d;
        }
        System.out.println(total);
    }
}
