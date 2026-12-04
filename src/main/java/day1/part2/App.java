package day1.part2;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;
import java.util.stream.Collectors;

public class App {
    public static void main(String[] args) {
        File myObj = new File("/home/schon/dev/adventofcode/src/main/java/day1/part2/list.txt");
        Map<Integer,Integer> counted = new HashMap<>() {};

        try (Scanner myReader = new Scanner(myObj)) {
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();
                counted.merge(Integer.valueOf(data.trim()), 1, Integer::sum);
            }
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }

        Map<Integer, Integer> sorted = counted.entrySet().stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue()
                        .thenComparing(Map.Entry.comparingByKey()))
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (a, b) -> a,
                        LinkedHashMap::new
                ));


        List<Map.Entry<Integer, Integer>> top3 = sorted.entrySet()
                .stream()
                .limit(3)
                .toList();

        System.out.println(top3);
    }
}
