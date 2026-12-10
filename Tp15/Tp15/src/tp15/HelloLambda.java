package tp15;

public class HelloLambda {

    public static void main(String[] args) {
        Runnable tache = () -> System.out.println("Bonjour Lambda");
        tache.run();
    }
}
