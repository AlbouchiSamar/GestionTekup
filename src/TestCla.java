import Crud.ClasseDAO;
import Model.Classe;

import java.util.List;
import java.util.Scanner;

public class TestCla {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ClasseDAO dao = new ClasseDAO();
        int choix;

        do {
            System.out.println("\nMENU CLASSE");
            System.out.println("1. Afficher toutes les classes");
            System.out.println("2. Chercher une classe par id");
            System.out.println("3. Ajouter une classe");
            System.out.println("4. Modifier une classe");
            System.out.println("5. Supprimer une classe");
            System.out.println("0. Retour");
            System.out.print("Votre choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {
                case 1:
                    List<Classe> liste = dao.listerClasses();
                    for (Classe c : liste) {
                        System.out.println(c);
                    }
                    break;

                case 2:
                    System.out.print("Entrer l'id de la classe : ");
                    int idRecherche = sc.nextInt();
                    sc.nextLine();

                    Classe cTrouvee = dao.chercherClasseParId(idRecherche);

                    if (cTrouvee != null) {
                        System.out.println(cTrouvee);
                    } else {
                        System.out.println("Aucune classe trouvee.");
                    }
                    break;

                case 3:
                    Classe cAjout = new Classe();

                    System.out.print("Code classe : ");
                    cAjout.setCodeClasse(sc.nextLine());

                    System.out.print("Nom classe : ");
                    cAjout.setNomClasse(sc.nextLine());

                    System.out.print("Niveau : ");
                    cAjout.setNiveau(sc.nextLine());

                    System.out.print("Capacite : ");
                    cAjout.setCapacite(sc.nextInt());
                    sc.nextLine();

                    dao.ajouterClasse(cAjout);
                    break;

                case 4:
                    Classe cModif = new Classe();

                    System.out.print("Id classe : ");
                    cModif.setIdClasse(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Code classe : ");
                    cModif.setCodeClasse(sc.nextLine());

                    System.out.print("Nom classe : ");
                    cModif.setNomClasse(sc.nextLine());

                    System.out.print("Niveau : ");
                    cModif.setNiveau(sc.nextLine());

                    System.out.print("Capacite : ");
                    cModif.setCapacite(sc.nextInt());
                    sc.nextLine();

                    dao.modifierClasse(cModif);
                    break;

                case 5:
                    System.out.print("Entrer l'id de la classe a supprimer : ");
                    int idSupp = sc.nextInt();
                    sc.nextLine();

                    dao.supprimerClasse(idSupp);
                    break;

                case 0:
                    System.out.println("Retour.");
                    break;

                default:
                    System.out.println("Choix invalide.");
            }

        } while (choix != 0);
    }
}