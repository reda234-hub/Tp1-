package partie2;

import java.util.Scanner;

public class EX7 {public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Entrez la taille du tableau (N) : ");
    int N = sc.nextInt();

 
    int[] T = new int[N];

    
    System.out.println("Veuillez saisir les " + N + " entiers :");
    for (int i = 0; i < N; i++) {
        System.out.print("T[" + i + "] = ");
        T[i] = sc.nextInt();
    }
   int Max= T[0];
   int S=0;
   do { 
	   if (T[S] > Max) { 
		   Max=T[S];
		  
		   
	   }
	  
	   S++;
   
   }  while(S<N);
   
   System.out.println("le grand element du tableau est :"+Max);
   
   sc.close();
   }
   
}
