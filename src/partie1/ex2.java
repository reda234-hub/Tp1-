package partie1;
import java.util.Scanner;

public class ex2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);        
        
       
        int n = 0, m = 0, p = 0;

        for (int i = 0; i < 3; i++) {
            System.out.println("Saisie n°" + (i + 1) + ":");
            System.out.println("Entrez trois nombres (n, m, p) : ");
            n = sc.nextInt();
            m = sc.nextInt();
            p = sc.nextInt();  
            
            
            if (n > m && n > p) {
                System.out.println("Le plus grand est n : " + n);
            } else if (m > p && m > n) {
                System.out.println("Le plus grand est m : " + m);
            } else {
                System.out.println("Le plus grand est p : " + p);
            }
        }
        
        sc.close(); 
    }
}