import java.util.Scanner;

 class MiniATM {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


       int solde = 1000;


        int choix;


        do {

            System.out.println("\n--- Mini Distributeur ATM ---");
            System.out.println("1. Consulter le solde");
            System.out.println("2. Dépôt");
            System.out.println("3. Retrait");
            System.out.println("4. Quitter");
            System.out.print("Entrez votre choix (1-4): ");

            choix = scanner.nextInt();


            switch (choix) {
                case 1:

                    System.out.println("Votre solde actuel est: " + solde + " DH.");
                    break;

                case 2:

                    System.out.print("Entrez le montant du dépôt: ");
                    int montantDepot = scanner.nextInt();
                    solde = solde + montantDepot;
                    System.out.println("Dépôt effectué. Nouveau solde: " + solde + " DH.");
                    break;

                case 3:

                    System.out.print("Entrez le montant du retrait: ");
                    int montantRetrait = scanner.nextInt();


                    if (montantRetrait > solde) {
                        System.out.println(" Solde insuffisant");
                    } else {
                        solde = solde - montantRetrait;
                        System.out.println("Retrait effectué. Nouveau solde: " + solde + " DH.");
                    }
                    break;

                case 4:

                    System.out.println("Merci d'avoir utilisé nos services. Au revoir!");
                    break;

                default:

                    System.out.println("Choix invalide. Veuillez réessayer.");
            }

        } while (choix != 4);


  scanner.close();
    }
}