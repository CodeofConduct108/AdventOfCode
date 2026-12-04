package day4.part1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class App {
    public void main(String[] args) {
        int totallength = 0;
        try {
            List<String> codes = Files.readAllLines(
                    Path.of("/home/schon/dev/adventofcode/src/main/java/day4/part1/file.txt"));

            for (String code : codes) {
                int len = 0;
                boolean works = false;

                while (!works) {
                    len++;
                    works = true;

                    for (int i = 0; i < code.length(); i++) {
                        for (int j = i + len; j < code.length(); j += len) {
                            char a = code.charAt(i);
                            char b = code.charAt(j);

                            if (a != b && a != '?' && b != '?') {
                                works = false;
                            }
                        }
                    }
                }

                totallength += len;
            }

            System.out.println(totallength);
        } catch (Exception e) {
            System.out.println("A happy little error trys to give you a cookie.");
        }
    }
}
