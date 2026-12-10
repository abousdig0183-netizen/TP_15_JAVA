package tp15;

import java.util.function.Function;

@FunctionalInterface
interface FonctionTernaire<A, B, C, R> {

    R executer(A a, B b, C c);

    default <V> FonctionTernaire<A, B, C, V> puis(
            Function<? super R, ? extends V> suite) {

        return (a, b, c) -> suite.apply(this.executer(a, b, c));
    }
}

public class DemoTriFonction {

    public static void main(String[] args) {
        FonctionTernaire<Integer, Integer, Integer, Integer> total =
                (a, b, c) -> a + b + c;

        FonctionTernaire<Integer, Integer, Integer, Integer> totalDouble =
                total.puis(v -> v * 2);

        System.out.println("Somme : " + total.executer(1, 2, 3));
        System.out.println("Somme doublée : " + totalDouble.executer(1, 2, 3));
    }
}
