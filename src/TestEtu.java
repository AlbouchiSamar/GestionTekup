import Crud.EtudiantDAO;
import Model.Etudiant;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;

public class TestEtu
{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EtudiantDAO dao = new EtudiantDAO();
        int choix;

        do {
            System.out.println("MENU ETUDIANT ");
            System.out.println("1. Afficher tous les etudiants");
            System.out.println("2. Chercher un etudiant par id");
            System.out.println("3. Ajouter un etudiant");
            System.out.println("4. Modifier un etudiant");
            System.out.println("5. Supprimer un etudiant");
            System.out.println("0. Retour");
            System.out.print("Votre choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {
                case 1:
                    List<Etudiant> liste = dao.listerEtudiants();
                    for (Etudiant e : liste) {
                        System.out.println(e);
                    }
                    break;

                case 2:
                    System.out.print("Entrer l'id de l'etudiant : ");
                    int idRecherche = sc.nextInt();
                    sc.nextLine();

                    Etudiant eTrouve = dao.chercherEtudiantParId(idRecherche);

                    if (eTrouve != null) {
                        System.out.println(eTrouve);
                    } else {
                        System.out.println("Aucun etudiant trouve.");
                    }
                    break;

                case 3:
                    Etudiant eAjout = new Etudiant();

                    System.out.print("Id utilisateur : ");
                    eAjout.setIdUtilisateur(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Matricule : ");
                    eAjout.setMatricule(sc.nextLine());

                    System.out.print("Nom : ");
                    eAjout.setNom(sc.nextLine());

                    System.out.print("Prenom : ");
                    eAjout.setPrenom(sc.nextLine());

                    System.out.print("Sexe (HOMME/FEMME) : ");
                    eAjout.setSexe(sc.nextLine());

                    System.out.print("Date de naissance (yyyy-mm-dd) : ");
                    eAjout.setDateNaissance(Date.valueOf(sc.nextLine()));

                    System.out.print("Email : ");
                    eAjout.setEmail(sc.nextLine());

                    System.out.print("Telephone : ");
                    eAjout.setTelephone(sc.nextLine());

                    System.out.print("Adresse : ");
                    eAjout.setAdresse(sc.nextLine());

                    System.out.print("Statut : ");
                    eAjout.setStatut(sc.nextLine());

                    dao.ajouterEtudiant(eAjout);
                    break;

                case 4:
                    Etudiant eModif = new Etudiant();

                    System.out.print("Id etudiant : ");
                    eModif.setIdEtudiant(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Id utilisateur : ");
                    eModif.setIdUtilisateur(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Matricule : ");
                    eModif.setMatricule(sc.nextLine());

                    System.out.print("Nom : ");
                    eModif.setNom(sc.nextLine());

                    System.out.print("Prenom : ");
                    eModif.setPrenom(sc.nextLine());

                    System.out.print("Sexe (HOMME/FEMME) : ");
                    eModif.setSexe(sc.nextLine());

                    System.out.print("Date de naissance (yyyy-mm-dd) : ");
                    eModif.setDateNaissance(Date.valueOf(sc.nextLine()));

                    System.out.print("Email : ");
                    eModif.setEmail(sc.nextLine());

                    System.out.print("Telephone : ");
                    eModif.setTelephone(sc.nextLine());

                    System.out.print("Adresse : ");
                    eModif.setAdresse(sc.nextLine());

                    System.out.print("Statut : ");
                    eModif.setStatut(sc.nextLine());

                    dao.modifierEtudiant(eModif);
                    break;

                case 5:
                    System.out.print("Entrer l'id de l'etudiant a supprimer : ");
                    int idSupp = sc.nextInt();
                    sc.nextLine();

                    dao.supprimerEtudiant(idSupp);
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