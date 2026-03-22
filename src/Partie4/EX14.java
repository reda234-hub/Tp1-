package Partie4;

import java.util.Scanner;

public class EX14 { public static void main (String[]args) {
	Scanner sc= new Scanner(System.in);
	System.out.print("Entrez une chaîne de caractères : ");
	String texte = sc.nextLine();
	String inverse ="";
	int G=0;
	for(int i=texte.length()-1;i>=0;i--) {
		
		inverse  = inverse + texte.charAt(i);
		
		
	}
	
	
	
	
	System.out.println("la chaine inverse est :" + inverse );
	for(int j=0;j<texte.length();j++) {
		
		if(inverse.charAt(j)==texte.charAt(j)) {
			G++;
			
		}
		
	}
	
	if (G==texte.length()) {
		
		System.out.println("la chaine est palindrome" );

	}else {
		System.out.println("la chaine n est pas palindrome" );
	}
	
	
	
	
sc.close() ;	
    }
}


