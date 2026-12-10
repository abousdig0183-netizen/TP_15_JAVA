package tp15;

import java.util.stream.IntStream;

public class CalculFactorielle {

    public static void main(String[] args) {
        int limite = 5;

        long resultat = IntStream.rangeClosed(1, limite)
                .reduce(1, (acc, v) -> acc * v);

        System.out.println(limite + "! = " + resultat);
    }
}
