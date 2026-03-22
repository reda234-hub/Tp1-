package Partie4;

import java.util.Scanner;

public class EX13 {
	 public static void main (String[]args) {
	    	Scanner sc= new Scanner(System.in);
	    	System.out.print("Entrez une chaîne de caractères : ");
	    	String texte = sc.nextLine();
	    	String inverse ="";
	    	for(int i=texte.length()-1;i>=0;i--) {
	    		
	    		inverse  = inverse + texte.charAt(i);
	    		
	    		
	    	}
	 	
	    	
	    	
	    	
	    	System.out.println("la chaine inverse est :" + inverse );
	    	
	    	
	   sc.close() ;	
	 }
}
