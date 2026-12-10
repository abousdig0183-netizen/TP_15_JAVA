package tp15;

public class DemoCalculs {

    public static void main(String[] args) {
        OperationBinaire somme = (x, y) -> x + y;
        OperationBinaire produit = (x, y) -> x * y;

        System.out.println("Addition : " + somme.executer(5, 3));
        System.out.println("Multiplication : " + produit.executer(5, 3));
    }
}
