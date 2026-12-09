package day3.part1;

import java.io.FileInputStream;
import java.io.IOException;

public class App {
    public static void main(String[] args) throws IOException {
        byte[] in;
        try (FileInputStream file = new FileInputStream("/home/schon/dev/adventofcode/src/main/java/day3/part1/file.txt")) {
            in = file.readAllBytes();
        }
        int stride = 0;
        while (stride < in.length && in[stride] != '\n') stride++;
        int width = stride > 0 && in[stride - 1] == '\r' ? stride - 1 : stride;
        stride++;
        int height = (in.length + 1) / stride;

        int[] rows = new int[in.length];
        int[] cols = new int[in.length];
        int trees = 0;
        for (int r = 0; r < height; r++) {
            for (int c = 0; c < width; c++) {
                if (in[r * stride + c] == '#') {
                    rows[trees] = r;
                    cols[trees++] = c;
                }
            }
        }

        int squares = 0;
        for (int a = 0; a < trees; a++) {
            int ra = rows[a], ca = cols[a];
            for (int b = a + 1; b < trees && rows[b] == ra; b++) {
                int cb = cols[b];
                int bottom = (ra + cb - ca) * stride;
                if (ra + cb - ca < height && in[bottom + ca] == '#' && in[bottom + cb] == '#') squares++;
            }
        }
        System.out.println(squares);
    }
}
