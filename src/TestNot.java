import Crud.NoteDAO;
import Model.Note;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;

public class TestNot {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        NoteDAO dao = new NoteDAO();
        int choix;

        do {
            System.out.println("TEST NOTE DAO ");
            System.out.println("1. Afficher toutes les notes");
            System.out.println("2. Chercher une note par id");
            System.out.println("3. Ajouter une note");
            System.out.println("4. Modifier une note");
            System.out.println("5. Supprimer une note");
            System.out.println("0. Quitter");
            System.out.print("Choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {
                case 1:
                    List<Note> liste = dao.listerNotes();
                    for (Note n : liste) {
                        System.out.println(n);
                    }
                    break;

                case 2:
                    System.out.print("Id note : ");
                    int idRecherche = sc.nextInt();
                    sc.nextLine();

                    Note nTrouvee = dao.chercherNoteParId(idRecherche);
                    if (nTrouvee != null) {
                        System.out.println(nTrouvee);
                    } else {
                        System.out.println("Aucune note trouvee.");
                    }
                    break;

                case 3:
                    Note nAjout = new Note();

                    System.out.print("Id etudiant : ");
                    nAjout.setIdEtudiant(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Id matiere : ");
                    nAjout.setIdMatiere(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Type note (CC/TP/EXAMEN) : ");
                    nAjout.setTypeNote(sc.nextLine());

                    System.out.print("Valeur : ");
                    nAjout.setValeur(sc.nextDouble());
                    sc.nextLine();

                    System.out.print("Semestre : ");
                    nAjout.setSemestre(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Date note (yyyy-mm-dd) : ");
                    nAjout.setDateNote(Date.valueOf(sc.nextLine()));

                    System.out.print("Commentaire : ");
                    nAjout.setCommentaire(sc.nextLine());

                    dao.ajouterNote(nAjout);
                    break;

                case 4:
                    Note nModif = new Note();

                    System.out.print("Id note : ");
                    nModif.setIdNote(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Id etudiant : ");
                    nModif.setIdEtudiant(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Id matiere : ");
                    nModif.setIdMatiere(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Type note (CC/TP/EXAMEN) : ");
                    nModif.setTypeNote(sc.nextLine());

                    System.out.print("Valeur : ");
                    nModif.setValeur(sc.nextDouble());
                    sc.nextLine();

                    System.out.print("Semestre : ");
                    nModif.setSemestre(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Date note (yyyy-mm-dd) : ");
                    nModif.setDateNote(Date.valueOf(sc.nextLine()));

                    System.out.print("Commentaire : ");
                    nModif.setCommentaire(sc.nextLine());

                    dao.modifierNote(nModif);
                    break;

                case 5:
                    System.out.print("Id note a supprimer : ");
                    int idSupp = sc.nextInt();
                    sc.nextLine();

                    dao.supprimerNote(idSupp);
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