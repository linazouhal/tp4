package exercice3;
import java.util.*;
import java.util.function.*;
public class test {

	public static void main(String[] args) {
		Etudiant E1=new Etudiant("lina",18);
		Etudiant E2=new Etudiant("sara",8);
		Etudiant E3=new Etudiant("safaa",15);
		Etudiant E4=new Etudiant("zineb",14);
		List<Etudiant> etudiants=Arrays.asList(E1,E2,E3,E4);
		Predicate<Etudiant> moyenneSup10=e->e.getMoyenne()>10;
		System.out.println("les etudiant de moyenne >10 : ");
		etudiants.stream()
		  .filter(moyenneSup10)
		  .forEach(System.out::println);
		
		System.out.println("les etudiants tries selon moyennes decroissant :");
	     
		Comparator<Etudiant> comparemoyenne=(e1,e2)->Double.compare(e2.getMoyenne(), e1.getMoyenne());
		etudiants.sort(comparemoyenne);
		etudiants.forEach(System.out::println); 
		
		Function<Etudiant,String>majuscule=e->e.getNom().toUpperCase();
		System.out.println("Noms en majuscules :");
        etudiants.stream()
                .map(majuscule)
                .forEach(System.out::println);
        
        double moyenneGenerale = etudiants.stream()
                .mapToDouble(Etudiant::getMoyenne)
                .average()
                .orElse(0);

        System.out.println("\nMoyenne générale : " + moyenneGenerale);
		
	}

}
