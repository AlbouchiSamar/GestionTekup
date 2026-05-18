import Crud.InscriptionDAO;
import Model.Inscription;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;

public class TestIns {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        InscriptionDAO dao = new InscriptionDAO();
        int choix;

        do {
            System.out.println(" TEST INSCRIPTION ");
            System.out.println("1. Afficher toutes les inscriptions");
            System.out.println("2. Chercher une inscription par id");
            System.out.println("3. Ajouter une inscription");
            System.out.println("4. Modifier une inscription");
            System.out.println("5. Supprimer une inscription");
            System.out.println("0. Quitter");
            System.out.print("Choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {

                case 1:
                    List<Inscription> liste = dao.listerInscriptions();
                    for (Inscription i : liste) {
                        System.out.println(i);
                    }
                    break;

                case 2:
                    System.out.print("Id inscription : ");
                    int idRecherche = sc.nextInt();
                    sc.nextLine();

                    Inscription iTrouvee = dao.chercherInscriptionParId(idRecherche);

                    if (iTrouvee != null) {
                        System.out.println(iTrouvee);
                    } else {
                        System.out.println("Aucune inscription trouvee.");
                    }
                    break;

                case 3:
                    Inscription iAjout = new Inscription();

                    System.out.print("Id etudiant : ");
                    iAjout.setIdEtudiant(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Id classe : ");
                    iAjout.setIdClasse(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Annee universitaire : ");
                    iAjout.setAnneeUniversitaire(sc.nextLine());

                    System.out.print("Date inscription (yyyy-mm-dd) : ");
                    iAjout.setDateInscription(Date.valueOf(sc.nextLine()));

                    System.out.print("Statut : ");
                    iAjout.setStatut(sc.nextLine());

                    dao.ajouterInscription(iAjout);
                    break;

                case 4:
                    Inscription iModif = new Inscription();

                    System.out.print("Id inscription : ");
                    iModif.setIdInscription(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Id etudiant : ");
                    iModif.setIdEtudiant(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Id classe : ");
                    iModif.setIdClasse(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Annee universitaire : ");
                    iModif.setAnneeUniversitaire(sc.nextLine());

                    System.out.print("Date inscription (yyyy-mm-dd) : ");
                    iModif.setDateInscription(Date.valueOf(sc.nextLine()));

                    System.out.print("Statut : ");
                    iModif.setStatut(sc.nextLine());

                    dao.modifierInscription(iModif);
                    break;

                case 5:
                    System.out.print("Id inscription a supprimer : ");
                    int idSupp = sc.nextInt();
                    sc.nextLine();

                    dao.supprimerInscription(idSupp);
                    break;

                case 0:
                    System.out.println("Fin.");
                    break;

                default:
                    System.out.println("Choix invalide.");
            }

        } while (choix != 0);

        sc.close();
    }
}