import java.util.Scanner;

public class CompteRebours {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrez un nombre: ");
        int nombre = scanner.nextInt();
        System.out.println("Compte à rebours :");
        for (int i = nombre; i >= 0; i--) {
            System.out.print(i + " ");
        }
        System.out.println();
        scanner.close();
    }
}