package day5.part1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class App {
    public static void main(String[] args) throws IOException {
        String text = Files.readString(Path.of("/home/schon/dev/adventofcode/src/main/java/day5/part1/file.txt"));
        List<String> buttons = new ArrayList<>();
        for (String part : text.trim().split("\\s+")) {
            buttons.add(part.substring(1, part.length() - 1));
        }

        Set<Long> seen = new HashSet<>();
        seen.add(0L);
        List<Long> current = List.of(0L);

        for (int round = 0; round < 3; round++) {
            List<Long> next = new ArrayList<>();
            for (long value : current) {
                for (String button : buttons) {
                    long result = press(value, button);
                    next.add(result);
                    seen.add(result);
                }
            }
            current = next;
        }
        long sum = 0;
        for (long n : seen) sum += n;
        System.out.println(sum);
    }

    static long press(long value, String button) {
        String digits = Long.toString(value);

        if (button.equals("oct"))       return Long.parseLong(Long.toOctalString(value));
        if (button.equals("bksp")) {
            if (digits.length() == 1) return 0;
            return Long.parseLong(digits.substring(0, digits.length() - 1));
        }
        if (button.startsWith("*"))     return value * Long.parseLong(button.substring(1));
        if (button.startsWith("/"))     return value / Long.parseLong(button.substring(1));
        if (button.contains("->")) {
            String[] parts = button.split("->");
            return Long.parseLong(digits.replace(parts[0], parts[1]));
        }
        if (value == 0) return Long.parseLong(button);
        return Long.parseLong(digits + button);
    }
}
