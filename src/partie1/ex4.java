package partie1;

import java.util.Scanner;

public class ex4 {
	public static void main (String[] args ) {
		 Scanner sc = new Scanner(System.in);
		 System.out.print("Entrez un nombre : ");
		 int N = sc.nextInt();
		 for (int i=0;i<=10;i++) {
			System.out.println("le table de multiplication est : " + i + "*" + N + "="+ i);
			
			 
			 
		 }
		 
		 
		 
		 sc.close(); 	 
	} 
	

}
