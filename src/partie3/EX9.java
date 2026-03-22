package partie3;

import java.util.Scanner;

public class EX9 {
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    

	    System.out.print("Entrez la taille du Matrices  : ");
	    int N = sc.nextInt();
	    int M = sc.nextInt();

	 
	    int[][] T = new int[N][M];
	    for(int i=0;i<N;i++) {
	    	for(int j=0;j<M;j++) {
	    		 System.out.print("T["+ i +"]["+j+"]=" );
	    		 T[i][j] = sc.nextInt();
	    	}
	    }
	    
	    int S=0;
	    for(int i=0;i<N;i++) {
	    	for(int j=0;j<M;j++) {
	    		 S=S+T[i][j];
	    	}
	    }
	    
	    
	    System.out.println("la somme de tous les elements dune matrices est :" + S);
	    
	    	sc.close();
	    }
}
