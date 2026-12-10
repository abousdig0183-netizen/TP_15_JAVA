package tp15;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class InterfacesFonctionnelles {

    public static void main(String[] args) {
        Predicate<Integer> pair = nb -> nb % 2 == 0;
        System.out.println("4 est pair ? " + pair.test(4));

        Function<Integer, Integer> double_ = nb -> nb * 2;
        System.out.println("Double de 5 : " + double_.apply(5));

        Consumer<String> imprimer = texte -> System.out.println("Message : " + texte);
        imprimer.accept("Bonjour");

        Supplier<String> accueil = () -> "Bienvenue en Java";
        System.out.println(accueil.get());
    }
}
