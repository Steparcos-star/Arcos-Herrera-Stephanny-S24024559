import java.util.Scanner;
public class Potencias{
	public static void main (String arg[]){
	 Scanner sc=new Scanner(System.in);
	 int base, potencia, resultado= 1;
	 System.out.println("Ingrese el número base: ");
	 base= sc.nextInt();
	 System.out.println("Ingrese la potencia: ");
	 potencia= sc.nextInt();
	  for (int i =1; i<= potencia; i++){
		resultado= resultado * base;
	  }
	  System.out.println("Resultado: " + resultado);
	}
}  