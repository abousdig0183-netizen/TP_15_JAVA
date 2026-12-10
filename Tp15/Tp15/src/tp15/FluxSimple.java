package tp15;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FluxSimple {

    public static void main(String[] args) {
        List<Integer> valeurs = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        List<Integer> sortie = valeurs.stream()
                .filter(v -> v % 2 == 0)
                .map(v -> v * 2)
                .collect(Collectors.toList());

        System.out.println("Résultat : " + sortie);
    }
}
