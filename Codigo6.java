import java.util.Scanner;

public class Codigo6 {

	public static void main(String[] args) {
		 int[] n = new int [20]; //Se agrega new para indicar que quiero un arreglo de 20 elementos

		    for (int i = 0; i < 20; i++) { //faltaba un + para indicar que se incremente
		      n[i] = (int)(Math.random() * 381) + 20;
		      System.out.print(n[i] + " ");//faltaba .out y se cambia a print
		    }
		    
		    Scanner sc = new Scanner(System.in); // se importa scanner para leer desde teclado
		    System.out.print("\n¿Qué números quiere resaltar? ");
		    System.out.print("(1 – los múltiplos de 5, 2 – los múltiplos de 7): ");
		    int opcion = sc.nextInt();//se elimina Integer.parseInt() porque scanner realiza la conversión de texto a número

		    int multiplo = (opcion == 1) ? 5 : 7;//El signo de interrogación y los dos puntos se encontraban al revés

		    for (int e : n) {//Solo es for y se cambia char por int porque estamos trabajando con números
		      if (e % multiplo == 0) {
		        System.out.print("[" + e + "] ");
		      }else { //faltaba llave antes de else
		        System.out.print(e + " ");//se cambia system in por system out
		      }//else
		    }//for
		    sc.close();
		    
	}//main
}//class

