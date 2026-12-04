package day2.part1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class App {
    public static void main(String[] args) throws IOException {
        byte[] in = Files.readAllBytes(Path.of("/home/schon/dev/adventofcode/src/main/java/day2/part1/file.txt"));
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
