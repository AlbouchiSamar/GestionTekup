import Crud.EnseignantDAO;
import Model.Enseignant;

import java.util.List;
import java.util.Scanner;

public class TestEns {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EnseignantDAO dao = new EnseignantDAO();
        int choix;

        do {
            System.out.println("\nMENU ENSEIGNANT");
            System.out.println("1. Afficher tous les enseignants");
            System.out.println("2. Chercher un enseignant par id");
            System.out.println("3. Ajouter un enseignant");
            System.out.println("4. Modifier un enseignant");
            System.out.println("5. Supprimer un enseignant");
            System.out.println("0. Retour");
            System.out.print("Votre choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {
                case 1:
                    List<Enseignant> liste = dao.listerEnseignants();
                    for (Enseignant e : liste) {
                        System.out.println(e);
                    }
                    break;

                case 2:
                    System.out.print("Entrer l'id de l'enseignant : ");
                    int idRecherche = sc.nextInt();
                    sc.nextLine();

                    Enseignant eTrouve = dao.chercherEnseignantParId(idRecherche);

                    if (eTrouve != null) {
                        System.out.println(eTrouve);
                    } else {
                        System.out.println("Aucun enseignant trouve.");
                    }
                    break;

                case 3:
                    Enseignant eAjout = new Enseignant();

                    System.out.print("Id utilisateur : ");
                    eAjout.setIdUtilisateur(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Matricule enseignant : ");
                    eAjout.setMatriculeEnseignant(sc.nextLine());

                    System.out.print("Nom : ");
                    eAjout.setNom(sc.nextLine());

                    System.out.print("Prenom : ");
                    eAjout.setPrenom(sc.nextLine());

                    System.out.print("Email : ");
                    eAjout.setEmail(sc.nextLine());

                    System.out.print("Telephone : ");
                    eAjout.setTelephone(sc.nextLine());

                    System.out.print("Specialite : ");
                    eAjout.setSpecialite(sc.nextLine());

                    System.out.print("Statut : ");
                    eAjout.setStatut(sc.nextLine());

                    dao.ajouterEnseignant(eAjout);
                    break;

                case 4:
                    Enseignant eModif = new Enseignant();

                    System.out.print("Id enseignant : ");
                    eModif.setIdEnseignant(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Id utilisateur : ");
                    eModif.setIdUtilisateur(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Matricule enseignant : ");
                    eModif.setMatriculeEnseignant(sc.nextLine());

                    System.out.print("Nom : ");
                    eModif.setNom(sc.nextLine());

                    System.out.print("Prenom : ");
                    eModif.setPrenom(sc.nextLine());

                    System.out.print("Email : ");
                    eModif.setEmail(sc.nextLine());

                    System.out.print("Telephone : ");
                    eModif.setTelephone(sc.nextLine());

                    System.out.print("Specialite : ");
                    eModif.setSpecialite(sc.nextLine());

                    System.out.print("Statut : ");
                    eModif.setStatut(sc.nextLine());

                    dao.modifierEnseignant(eModif);
                    break;

                case 5:
                    System.out.print("Entrer l'id de l'enseignant a supprimer : ");
                    int idSupp = sc.nextInt();
                    sc.nextLine();

                    dao.supprimerEnseignant(idSupp);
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