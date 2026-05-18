import Crud.AbsenceDAO;
import Model.Absence;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;

public class TestAbs {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AbsenceDAO dao = new AbsenceDAO();
        int choix;

        do {
            System.out.println("TEST ABSENCE ");
            System.out.println("1. Afficher toutes les absences");
            System.out.println("2. Chercher une absence par id");
            System.out.println("3. Ajouter une absence");
            System.out.println("4. Modifier une absence");
            System.out.println("5. Supprimer une absence");
            System.out.println("0. Quitter");
            System.out.print("Choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {

                case 1:
                    List<Absence> liste = dao.listerAbsences();
                    for (Absence a : liste) {
                        System.out.println(a);
                    }
                    break;

                case 2:
                    System.out.print("Id absence : ");
                    int idRecherche = sc.nextInt();
                    sc.nextLine();

                    Absence aTrouvee = dao.chercherAbsenceParId(idRecherche);

                    if (aTrouvee != null) {
                        System.out.println(aTrouvee);
                    } else {
                        System.out.println("Aucune absence trouvee.");
                    }
                    break;

                case 3:
                    Absence aAjout = new Absence();

                    System.out.print("Id etudiant : ");
                    aAjout.setIdEtudiant(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Id matiere : ");
                    aAjout.setIdMatiere(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Date absence (yyyy-mm-dd) : ");
                    aAjout.setDateAbsence(Date.valueOf(sc.nextLine()));

                    System.out.print("Nombre heures : ");
                    aAjout.setNombreHeures(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Justification : ");
                    aAjout.setJustification(sc.nextLine());

                    System.out.print("Motif : ");
                    aAjout.setMotif(sc.nextLine());

                    dao.ajouterAbsence(aAjout);
                    break;

                case 4:
                    Absence aModif = new Absence();

                    System.out.print("Id absence : ");
                    aModif.setIdAbsence(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Id etudiant : ");
                    aModif.setIdEtudiant(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Id matiere : ");
                    aModif.setIdMatiere(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Date absence (yyyy-mm-dd) : ");
                    aModif.setDateAbsence(Date.valueOf(sc.nextLine()));

                    System.out.print("Nombre heures : ");
                    aModif.setNombreHeures(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Justification : ");
                    aModif.setJustification(sc.nextLine());

                    System.out.print("Motif : ");
                    aModif.setMotif(sc.nextLine());

                    dao.modifierAbsence(aModif);
                    break;

                case 5:
                    System.out.print("Id absence a supprimer : ");
                    int idSupp = sc.nextInt();
                    sc.nextLine();

                    dao.supprimerAbsence(idSupp);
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