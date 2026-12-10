package tp15;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class Individu {

    private String prenom;
    private int annees;

    public Individu(String prenom, int annees) {
        this.prenom = prenom;
        this.annees = annees;
    }

    public String getPrenom() {
        return prenom;
    }

    public int getAnnees() {
        return annees;
    }

    @Override
    public String toString() {
        return prenom + " (" + annees + ")";
    }
}

public class TriPersonnes {

    public static void main(String[] args) {
        List<Individu> groupe = Arrays.asList(
            new Individu("Alice", 30),
            new Individu("Bob", 25),
            new Individu("Charlie", 30)
        );

        Comparator<Individu> ordre = Comparator
                .comparingInt(Individu::getAnnees)
                .thenComparing(Individu::getPrenom);

        groupe.sort(ordre);

        System.out.println(groupe);
    }
}
