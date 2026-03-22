package partie1;
import java.util.Scanner;

public class ex1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez un nombre : ");
        int n = sc.nextInt();

        if (n >= 0) {
            System.out.println("Le nombre est positif.");
        } else {
            System.out.println("Le nombre est négatif.");
        }
        sc.close(); 
    }
}

