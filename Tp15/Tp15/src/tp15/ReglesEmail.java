package tp15;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class ReglesEmail {

    public static void main(String[] args) {
        List<Predicate<String>> contraintes = new ArrayList<>();

        contraintes.add(adresse -> adresse.contains("@"));
        contraintes.add(adresse -> adresse.length() > 5);
        contraintes.add(adresse -> !adresse.startsWith("-"));

        String adresseOk = "user@example.com";

        boolean resultatOk = contraintes.stream()
                .allMatch(c -> c.test(adresseOk));

        System.out.println("Email valide ? " + resultatOk);

        String adresseKo = "-bad";

        boolean resultatKo = contraintes.stream()
                .allMatch(c -> c.test(adresseKo));

        System.out.println("Email invalide ? " + resultatKo);
    }
}
