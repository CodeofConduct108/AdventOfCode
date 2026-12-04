package day3.part2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class App {
    public void main(String[] args) {
        try {
            List<String> grid = Files.readAllLines(
                    Path.of("/home/schon/dev/adventofcode/src/main/java/day3/part2/file.txt"));

            int squares = 0;
            int height = grid.size();
            int width = grid.get(0).length();

            for (int row = 0; row < height; row++) {
                for (int col = 0; col < width; col++) {
                    for (int size = 1; size < height - row && size < width - col; size++) {
                        for (int k = 0; k < size; k++) {
                            if (grid.get(row).charAt(col + k) == '#' &&
                                    grid.get(row + size - k).charAt(col) == '#' &&
                                    grid.get(row + k).charAt(col + size) == '#' &&
                                    grid.get(row + size).charAt(col + size - k) == '#') {
                                squares++;
                            }
                        }

                    }
                }
            }
            System.out.println(squares);
        } catch (IOException e) {
            System.out.println("A happy error walked around the corner :)");
        }
    }
}
