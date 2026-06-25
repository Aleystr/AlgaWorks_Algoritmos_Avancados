package Algoritmo_Avancado;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class DesafioListaAlunos {
    public static void main(String[] args) {
        try {
            List<String> linhas = Files.readAllLines(

                    Path.of("src/txtDesafio.txt")
            );

            List<String> novasLinhas =
                    linhas.stream()
                            .sorted(String.CASE_INSENSITIVE_ORDER)
                            .toList();

            Files.write(Path.of("src/resultado.txt"), novasLinhas);

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}