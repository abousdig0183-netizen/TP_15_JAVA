package tp15;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.function.Function;

public class GestionErreurs {

    public static void main(String[] args) {
        Function<Path, String> lecteur = chemin -> {
            try {
                return Files.readString(chemin);
            } catch (IOException ex) {
                return "Erreur : " + ex.getMessage();
            }
        };

        String contenu = lecteur.apply(Path.of("fichier_inexistant.txt"));

        System.out.println(contenu);
    }
}
