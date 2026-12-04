package day2.part2;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class App {
    public static void main(String[] args) {
        try {
            String colors = "roygbv";
            String instructions =
                    Files.readString(Path.of("/home/schon/dev/adventofcode/src/main/java/day2/part2/file.txt"), StandardCharsets.UTF_8);

            int[] count = new int[6];
            int finalcount = 0;
            int current = 0;
            int total = 0;

            for (int i = 0; i < instructions.length(); i++) {
                int color = colors.indexOf(instructions.charAt(i));
                if (color == -1) continue;

                count[color]++;
                total++;
            }

            for (int step = 0; step < total; step++) {
                for (int d = 6; d >= 1; d--) {
                    int target = (current + d) % 6;

                    if (count[target] != 0) {
                        count[target] -= 1;
                        finalcount += d;
                        current = target;
                        break;
                    }
                }
            }
            System.out.println(finalcount);
        } catch (IOException e) {
            System.out.println("Error :)");
        }
    }
}
