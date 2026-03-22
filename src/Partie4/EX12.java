package Partie4;
import java.util.Scanner;

public class EX12 {
       public static void main (String[]args) {
    	Scanner sc= new Scanner(System.in);
    	System.out.print("Entrez une chaîne de caractères : ");
    	String texte = sc.nextLine().toLowerCase();
    	int longeur = texte.length();
    	int S=0;
    	for(int i=0;i<longeur;i++) {
    		char B = texte.charAt(i);
    		if(B=='a'|| B=='e'|| B=='i'|| B=='o'|| B=='u'||B=='y') {
    			S++;
    			
    		}
    		
    		
    	}
    	
    	
    	   
    	   
    	   
    	  System.out.println("le nombre des voyelles est :" +S) ;
    	  sc.close(); 
    	   
       }
	
	
}
