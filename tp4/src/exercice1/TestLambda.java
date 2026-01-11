package exercice1;

public class TestLambda {

	public static void main(String[] args) {
		Operation addition=(a,b)->a+b;
		Operation Soustraction=(a,b)->a-b;
		Operation Multiplication=(a,b)->a*b;
		Operation Division=(a,b)->{
			if(b==0) {
				throw new ArithmeticException("division impossible");
			}
			else {
				return a/b;
			}
		};
		System.out.println("5 + 3 = " + addition.calculer(5, 3));
		System.out.println("5 - 3 = " + Soustraction.calculer(5, 3));
		System.out.println("5 x 3 = " + Multiplication.calculer(5, 3));
		try {
            System.out.println("5 / 0 = " + Division.calculer(5, 0));
        } catch (ArithmeticException e) {
            System.out.println("Erreur : " + e.getMessage());
        }


	} 

}
