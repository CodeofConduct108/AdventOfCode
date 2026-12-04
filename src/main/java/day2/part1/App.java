package day2.part1;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class App {
    public static void main(String[] args) {
        try {
            String colors = "roygbv";
            int current = 0;
            int finalcount = 0;
            String instructions =
                    Files.readString(Path.of("/home/schon/dev/adventofcode/src/main/java/day2/part1/file.txt"), StandardCharsets.UTF_8);

            for (int i = 0; i < instructions.length(); i++) {
                char instruction = instructions.charAt(i);
                int target = colors.indexOf(instruction);
                if (target == -1) continue;

                int distance = (target - current + 6) % 6;
                if (distance == 0) distance = 6;
                finalcount += distance;
                current = target;
            }
            System.out.println(finalcount);
        } catch (IOException e) {
            System.out.println("Error :)");
        }
    }
}
