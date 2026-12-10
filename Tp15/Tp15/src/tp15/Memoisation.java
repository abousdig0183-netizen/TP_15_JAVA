package tp15;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.stream.IntStream;

public class Memoisation {

    public static <K, V> Function<K, V> avecCache(Function<K, V> origine) {
        Map<K, V> memoire = new ConcurrentHashMap<>();
        return cle -> memoire.computeIfAbsent(cle, origine);
    }

    public static void main(String[] args) {
        Function<Integer, Long> fact = nb -> {
            System.out.println("Calcul de " + nb + "!");

            return IntStream.rangeClosed(1, nb)
                    .asLongStream()
                    .reduce(1L, (acc, v) -> acc * v);
        };

        Function<Integer, Long> factCache = avecCache(fact);

        System.out.println(factCache.apply(5));
        System.out.println(factCache.apply(5));
    }
}
