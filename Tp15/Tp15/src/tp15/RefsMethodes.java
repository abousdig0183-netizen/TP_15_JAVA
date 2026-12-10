package tp15;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class RefsMethodes {

    public static void main(String[] args) {
        List<String> prenoms = Arrays.asList("Alice", "Bob", "Charlie");

        Function<String, Integer> taille = String::length;
        System.out.println("Longueur de 'Alice' : " + taille.apply("Alice"));

        Function<String, String> majuscules = String::toUpperCase;
        System.out.println("Uppercase : " + majuscules.apply("monde"));

        Function<String, StringBuilder> fabrique = StringBuilder::new;
        System.out.println("SB : " + fabrique.apply("Test"));
    }
}
