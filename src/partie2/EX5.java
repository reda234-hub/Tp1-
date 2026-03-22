package partie2;

import java.util.Scanner;

public class EX5{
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

        
        System.out.println("\nLes éléments du tableau sont :");
        for (int i = 0; i < N; i++) {
            System.out.print(T[i] + " ");
        }

        sc.close();
    }
}