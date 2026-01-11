package exercice4;

import java.util.*;
import java.util.stream.*;

public class test {

    public static void main(String[] args) {

        List<Etudiant> etudiants = Arrays.asList(
                new Etudiant("Lina", 16),
                new Etudiant("Adam", 9),
                new Etudiant("Sara", 14),
                new Etudiant("Youssef", 11),
                new Etudiant("Imane", 18)
        );

       
        Map<String, List<Etudiant>> parMention =
                etudiants.stream()
                        .collect(Collectors.groupingBy(e -> {
                            if (e.getMoyenne() >= 16) return "Très Bien";
                            else if (e.getMoyenne() >= 14) return "Bien";
                            else if (e.getMoyenne() >= 12) return "Assez Bien";
                            else if (e.getMoyenne() >= 10) return "Passable";
                            else return "Ajourné";
                        }));

        System.out.println("Étudiants groupés par mention :");
        parMention.forEach((mention, liste) -> {
            System.out.println(mention + " : " + liste);
        });

        DoubleSummaryStatistics stats =
                etudiants.stream()
                        .mapToDouble(Etudiant::getMoyenne)
                        .summaryStatistics();
 
        System.out.println("\nStatistiques des moyennes :");
        System.out.println("Min : " + stats.getMin());
        System.out.println("Max : " + stats.getMax());
        System.out.println("Moyenne : " + stats.getAverage());

      
        List<List<String>> groupes = Arrays.asList(
                Arrays.asList("Lina", "Sara"),
                Arrays.asList("Adam", "Youssef"),
                Arrays.asList("Imane")
        );

        System.out.println("\nTous les noms (flatMap) :");
        groupes.stream()
               .flatMap(List::stream)
               .forEach(System.out::println);
    }
}