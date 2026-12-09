package day4.part1;

import java.io.FileInputStream;
import java.io.IOException;

public class App {
    public static void main(String[] args) throws IOException {
        byte[] in;
        try (FileInputStream file = new FileInputStream("/home/schon/dev/adventofcode/src/main/java/day4/part1/file.txt")) {
            in = file.readAllBytes();
        }
        int total = 0;
        int start = 0;
        for (int i = 0; i <= in.length; i++) {
            if (i == in.length || in[i] == '\n') {
                int end = i > start && in[i - 1] == '\r' ? i - 1 : i;
                if (end > start) total += shortest(in, start, end);
                start = i + 1;
            }
        }
        System.out.println(total);
    }

    static int shortest(byte[] code, int start, int end) {
        int length = end - start;
        next:
        for (int len = 1; len < length; len++) {
            for (int spot = start; spot < start + len; spot++) {
                byte c = '?';
                for (int i = spot; i < end; i += len) {
                    byte x = code[i];
                    if (x == '?') continue;
                    if (c == '?') c = x;
                    else if (c != x) continue next;
                }
            }
            return len;
        }
        return length;
    }
}
