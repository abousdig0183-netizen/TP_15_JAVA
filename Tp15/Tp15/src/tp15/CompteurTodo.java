package tp15;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class CompteurTodo {

    public static void main(String[] args) {
        try (Stream<Path> sources = Files.list(Path.of("src", "tp15"))) {

            long total = sources
                    .filter(f -> f.toString().endsWith(".java"))
                    .mapToLong(f -> {
                        try (Stream<String> contenu = Files.lines(f)) {
                            return contenu
                                    .filter(ligne -> ligne.contains("TODO"))
                                    .count();
                        } catch (IOException ex) {
                            System.err.println("Erreur : " + ex.getMessage());
                            return 0;
                        }
                    })
                    .sum();

            System.out.println("Total de TODO : " + total);

        } catch (IOException ex) {
            System.err.println("Erreur : " + ex.getMessage());
        }
    }
}
