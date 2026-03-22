package partie2;

import java.util.Scanner;

public class EX6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez la taille du tableau (N) : ");
        int N = sc.nextInt();

     
        int[] T = new int[N];

        
        System.out.println("Veuillez saisir les " + N + " entiers :");
        for (int i = 0; i < N; i++) {
            System.out.print("T[" + i + "] = ");
            T[i] = sc.nextInt();
        }
        System.out.println("veuillez entrer le nombre recherche:");
        int F = sc.nextInt();
        int S = 0;
        while(S < N) {
        	if(T[S]  ==  F) {
        	System.out.println("la position est :"+ S);
        	break;
        	}else {  S++;
        	
        	}
        	
        	
        }
       
        System.out.println("le nombre"  + F + "n est pas trouvable ");
        
        sc.close();
    }
}