package tp15;

import java.util.function.IntPredicate;
import java.util.function.IntUnaryOperator;

public class SpecialisationsPrimitives {

    public static void main(String[] args) {
        IntPredicate positif = nb -> nb > 0;

        System.out.println("5 est positif ? " + positif.test(5));
        System.out.println("-3 est positif ? " + positif.test(-3));

        IntUnaryOperator plusUn = nb -> nb + 1;

        System.out.println("Incrément de 10 : " + plusUn.applyAsInt(10));
    }
}
