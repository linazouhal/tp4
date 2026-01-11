package exercice2;
import java.util.*;
import java.util.function.*;
public class InterfaceStandard {

	public static void main(String[] args) {
		List <Integer> nombre = Arrays.asList(5,11,10,22,31);
       Predicate<Integer> nbrpair=n->n%2==0;
       Predicate<Integer> sup10 = n->n>10;
       System.out.println("les nombre pair:");
       nombre.stream()
         .filter(nbrpair)
         .forEach(System.out::println);
       System.out.println("les nombre superieurs a 10: ");
       nombre.stream()
        .filter(sup10)
        .forEach(System.out::println);
       List<String> noms=Arrays.asList("Lina","Safaa","Zineb","Sara","Yassamine");
       
       Function<String,String> majuscule=s->s.toUpperCase();
       Function<String,String>minuscule=s->s.toLowerCase();
       Function<String,Integer> longueur=s->s.length();
       
       System.out.println("en majuscule:");
       noms.stream()
        .map(majuscule)
        .forEach(System.out::println);
       System.out.println("en minuscule:");
       noms.stream()
        .map(minuscule)
        .forEach(System.out::println);
       System.out.println("la longueur:");
       noms.stream()
        .map(longueur)
        .forEach(System.out::println);
       
       Comparator<String> comparerLongueur =
               (n1, n2) -> Integer.compare(n1.length(), n2.length());

       noms.sort(comparerLongueur);

       System.out.println("Noms triés par longueur :");
       noms.forEach(System.out::println);
	}
 
}
