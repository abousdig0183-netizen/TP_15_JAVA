package tp15;

import java.util.function.Function;

public class Chainage {

    public static void main(String[] args) {
        Function<Integer, Integer> fois2 = v -> v * 2;
        Function<Integer, Integer> plus1 = v -> v + 1;

        Function<Integer, Integer> chaine1 = fois2.andThen(plus1);
        System.out.println("Pipeline 1 (5) : " + chaine1.apply(5));

        Function<Integer, Integer> chaine2 = fois2.compose(plus1);
        System.out.println("Pipeline 2 (5) : " + chaine2.apply(5));
    }
}
