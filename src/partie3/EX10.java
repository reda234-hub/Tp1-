package partie3;

import java.util.Scanner;

public class EX10 {
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    

	    System.out.print("Entrez la taille du Matrices  : ");
	    int N = sc.nextInt();
	    int M = sc.nextInt();

	 
	    int[][] T = new int[N][M];
	    int[][] F = new int [M][N];
	    for(int i=0;i<N;i++) {
	    	for(int j=0;j<M;j++) {
	    		 System.out.print("T["+ i +"]["+j+"]=" );
	    		 T[i][j] = sc.nextInt();
	    	}
	    	
	    }
	    for(int i=0;i<N;i++) {
	    	for(int j=0;j<M;j++) {
	    		F[j][i]=T[i][j];
	    	}
	    	
	    }
	    
	    
	    sc.close();
	}
}
