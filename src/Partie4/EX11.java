

package Partie4;

import java.util.Scanner;

public class EX11 {
    public static void main(String[] args) {
    
        Scanner sc = new Scanner(System.in);

      
        System.out.print("Entrez une chaîne de caractères : ");
        
       
        String texte = sc.nextLine();

        
        int longueur = texte.length();

        
        System.out.println("La longueur de la chaîne est : " + longueur);

        sc.close(); 
    }
}