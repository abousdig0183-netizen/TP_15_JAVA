package tp15;

import java.util.function.BiFunction;
import java.util.function.Function;

public class FormesLambda {

    public static void main(String[] args) {
        Function<Integer, Integer> auCarre = nb -> nb * nb;
        System.out.println("Carré de 4 : " + auCarre.apply(4));

        BiFunction<Integer, Integer, Integer> additionner = (x, y) -> x + y;
        System.out.println("Somme de 2 et 3 : " + additionner.apply(2, 3));

        Function<Integer, String> decrire = nb -> {
            String texte = "Valeur : " + nb;
            return texte;
        };
        System.out.println(decrire.apply(10));
    }
}
