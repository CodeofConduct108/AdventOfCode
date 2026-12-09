package day4.part2;

import java.io.FileInputStream;
import java.io.IOException;

public class App {
    public static void main(String[] args) throws IOException {
        byte[] in;
        try (FileInputStream file = new FileInputStream("/home/schon/dev/adventofcode/src/main/java/day4/part2/file.txt")) {
            in = file.readAllBytes();
        }
        int length = 0;
        for (byte b : in) {
            if (b != '\n' && b != '\r') in[length++] = b;
        }
        System.out.println(shortest(in, 0, length));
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
