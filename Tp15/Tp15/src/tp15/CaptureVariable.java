package tp15;

import java.util.function.IntUnaryOperator;

public class CaptureVariable {

    public static void main(String[] args) {
        int facteur = 5;

        IntUnaryOperator fois = nb -> nb * facteur;

        System.out.println("10 * 5 = " + fois.applyAsInt(10));
    }
}
