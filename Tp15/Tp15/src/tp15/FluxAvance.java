package tp15;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FluxAvance {

    public static void main(String[] args) {
        List<String> langages = Arrays.asList("java", "python", "java", "c", "python", "java");

        Map<String, Long> occurrences = langages.stream()
                .collect(Collectors.groupingBy(l -> l, Collectors.counting()));

        System.out.println("Comptage : " + occurrences);

        int total = langages.stream()
                .mapToInt(String::length)
                .sum();

        System.out.println("Somme des longueurs : " + total);
    }
}
