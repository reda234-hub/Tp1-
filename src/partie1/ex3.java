package partie1;

import java.util.Scanner;

public class ex3 {
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);   
	        System.out.print("Entrez un nombre : ");
	        int N = sc.nextInt();
	        int i = 1;
	        int S=0;
	        while(i<=N) {
	        	S=S+i;
	        	i=i+1;
	        	
	        	
	        }
	 
	 
	 
	        System.out.println("la somme est " + S);
	        sc.close();
	 
	 
	 
	 
	 }
	 
}
