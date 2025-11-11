import java.util.Scanner;
public class TrianguloFloyd{
	public static void main (String arg[]){
	 Scanner sc=new Scanner (System.in);
	  int N, num=1;
	  System.out.println("Ingrese la altura de su Triangulo: ");
	  N= sc.nextInt();
		for (int i=1; i<=N; i++) {
		    for (int j=1; j<= i; j++) {
			System.out.print(num + " ");
			num++;
		    }
		    System.out.println();
	        }
	}
}	