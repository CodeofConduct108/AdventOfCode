package day1.part1;

import java.io.FileInputStream;
import java.io.IOException;

public class App {
    public static void main(String[] args) throws IOException {
        byte[] in;
        try (FileInputStream file = new FileInputStream("/home/schon/dev/adventofcode/src/main/java/day1/part1/list.txt")) {
            in = file.readAllBytes();
        }
        int[] count = new int[1000];
        int n = 0;
        boolean digits = false;
        for (byte b : in) {
            if (b >= '0' && b <= '9') {
                n = n * 10 + (b - '0');
                digits = true;
            } else if (digits) {
                count[n]++;
                n = 0;
                digits = false;
            }
        }
        if (digits) count[n]++;

        StringBuilder out = new StringBuilder("[");
        for (int place = 0; place < 3; place++) {
            int best = -1;
            for (int i = 0; i < 1000; i++) {
                if (count[i] > 0 && (best == -1 || count[i] > count[best])) best = i;
            }
            if (best == -1) break;
            if (place > 0) out.append(", ");
            out.append(best).append('=').append(count[best]);
            count[best] = 0;
        }
        System.out.println(out.append(']'));
    }
}
