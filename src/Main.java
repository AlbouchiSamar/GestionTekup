import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choix;

        do {
            System.out.println("\nMENU PRINCIPAL DES TESTS");
            System.out.println("1. Tester la connexion");
            System.out.println("2. Tester le login");
            System.out.println("3. Tester Etudiant");
            System.out.println("4. Tester Classe");
            System.out.println("5. Tester Enseignant");
            System.out.println("6. Tester Matiere");
            System.out.println("7. Tester Inscription");
            System.out.println("8. Tester Note");
            System.out.println("9. Tester Absence");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");

            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {
                case 1:
                    TestConn.main(args);
                    break;
                case 2:
                    TestLog.main(args);
                    break;
                case 3:
                    TestEtu.main(args);
                    break;
                case 4:
                    TestCla.main(args);
                    break;
                case 5:
                    TestEns.main(args);
                    break;
                case 6:
                    TestMat.main(args);
                    break;
                case 7:
                    TestIns.main(args);
                    break;
                case 8:
                    TestNot.main(args);
                    break;
                case 9:
                    TestAbs.main(args);
                    break;
                case 0:
                    System.out.println("Fin du programme.");
                    break;
                default:
                    System.out.println("Choix invalide.");
            }

        } while (choix != 0);

        sc.close();
    }
}