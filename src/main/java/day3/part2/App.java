package day3.part2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class App {
    public static void main(String[] args) throws IOException {
        byte[] in = Files.readAllBytes(Path.of("/home/schon/dev/adventofcode/src/main/java/day3/part2/file.txt"));
        int stride = 0;
        while (stride < in.length && in[stride] != '\n') stride++;
        int width = stride > 0 && in[stride - 1] == '\r' ? stride - 1 : stride;
        stride++;
        int height = (in.length + 1) / stride;

        int[] rows = new int[in.length];
        int[] cols = new int[in.length];
        int[] rowStart = new int[height + 1];
        int trees = 0;
        for (int r = 0; r < height; r++) {
            rowStart[r] = trees;
            for (int c = 0; c < width; c++) {
                if (in[r * stride + c] == '#') {
                    rows[trees] = r;
                    cols[trees++] = c;
                }
            }
        }
        rowStart[height] = trees;

        int squares = 0;
        for (int a = 0; a < trees; a++) {
            int ra = rows[a], ca = cols[a];
            int lastRow = Math.min(ra + ca, height - 1);
            for (int rb = ra; rb <= lastRow; rb++) {
                int dr = rb - ra;
                int leftCol = ca - dr;
                for (int b = rowStart[rb]; b < rowStart[rb + 1]; b++) {
                    int dc = cols[b] - ca;
                    if (dc <= 0) continue;
                    if (rb + dc >= height) break;
                    if (in[(rb + dc) * stride + cols[b] - dr] == '#'
                            && in[(ra + dc) * stride + leftCol] == '#') squares++;
                }
            }
        }
        System.out.println(squares);
    }
}
