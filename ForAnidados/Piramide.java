import java.util.Scanner;
public class Piramide{
	public static void main (String arg[]){
	 Scanner sc= new Scanner (System.in);
	 int N;
	 System.out.println("Ingrese la altura que desea su pirámide: ");
	 N= sc.nextInt();
	    for (int i=1; i<=N; i++){
		// espacios (izquierda)
		for (int e =1; e <=N - i; e ++){
			System.out.print(" ");
		}
		// asteriscos 
		for (int j=1; j<= (2 *i - 1); j++){
			System.out.print("*");
		}
		System.out.println();
	    }
	}
}		 