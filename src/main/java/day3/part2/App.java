package day3.part2;

import java.io.FileInputStream;
import java.io.IOException;

public class App {
    public static void main(String[] args) throws IOException {
        byte[] in;
        try (FileInputStream file = new FileInputStream("/home/schon/dev/adventofcode/src/main/java/day3/part2/file.txt")) {
            in = file.readAllBytes();
        }
        int stride = 0;
        while (stride < in.length && in[stride] != '\n') stride++;
        int width = stride > 0 && in[stride - 1] == '\r' ? stride - 1 : stride;
        stride++;
        int height = (in.length + 1) / stride;

        int[] cols = new int[in.length];
        int[] first = new int[height * (width + 1)];
        int trees = 0;
        for (int r = 0; r < height; r++) {
            int line = r * stride;
            int row = r * (width + 1);
            for (int c = 0; c < width; c++) {
                first[row + c] = trees;
                if (in[line + c] == '#') cols[trees++] = c;
            }
            first[row + width] = trees;
        }

        int squares = 0;
        for (int ra = 0; ra < height; ra++) {
            int lineA = ra * stride;
            for (int ca = 0; ca < width; ca++) {
                if (in[lineA + ca] != '#') continue;
                squares += from(in, first, cols, stride, width, height, ra, ca);
            }
        }
        System.out.println(squares);
    }

    static int from(byte[] in, int[] first, int[] cols, int stride, int width, int height, int ra, int ca) {
        int found = 0;
        int lastRow = Math.min(ra + ca, height - 1);
        for (int rb = ra; rb <= lastRow; rb++) {
            int dr = rb - ra;
            int row = rb * (width + 1);
            int end = first[row + Math.min(width, ca + height - rb)];
            for (int b = first[row + ca + 1]; b < end; b++) {
                int cb = cols[b];
                int dc = cb - ca;
                if (in[(rb + dc) * stride + cb - dr] == '#'
                        && in[(ra + dc) * stride + ca - dr] == '#') found++;
            }
        }
        return found;
    }
}
