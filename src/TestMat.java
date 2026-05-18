import Crud.MatiereDAO;
import Model.Matiere;

import java.util.List;
import java.util.Scanner;

public class TestMat {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        MatiereDAO dao = new MatiereDAO();
        int choix;

        do {
            System.out.println(" TEST MATIERE DAO");
            System.out.println("1. Afficher toutes les matieres");
            System.out.println("2. Chercher une matiere par id");
            System.out.println("3. Ajouter une matiere");
            System.out.println("4. Modifier une matiere");
            System.out.println("5. Supprimer une matiere");
            System.out.println("0. Quitter");
            System.out.print("Choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {
                case 1:
                    List<Matiere> liste = dao.listerMatieres();
                    for (Matiere m : liste) {
                        System.out.println(m);
                    }
                    break;

                case 2:
                    System.out.print("Id matiere : ");
                    int idRecherche = sc.nextInt();
                    sc.nextLine();

                    Matiere mTrouvee = dao.chercherMatiereParId(idRecherche);
                    if (mTrouvee != null) {
                        System.out.println(mTrouvee);
                    } else {
                        System.out.println("Aucune matiere trouvee.");
                    }
                    break;

                case 3:
                    Matiere mAjout = new Matiere();

                    System.out.print("Code matiere : ");
                    mAjout.setCodeMatiere(sc.nextLine());

                    System.out.print("Nom matiere : ");
                    mAjout.setNomMatiere(sc.nextLine());

                    System.out.print("Coefficient : ");
                    mAjout.setCoefficient(sc.nextDouble());
                    sc.nextLine();

                    System.out.print("Semestre : ");
                    mAjout.setSemestre(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Volume horaire : ");
                    mAjout.setVolumeHoraire(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Id enseignant : ");
                    mAjout.setIdEnseignant(sc.nextInt());
                    sc.nextLine();

                    dao.ajouterMatiere(mAjout);
                    break;

                case 4:
                    Matiere mModif = new Matiere();

                    System.out.print("Id matiere : ");
                    mModif.setIdMatiere(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Code matiere : ");
                    mModif.setCodeMatiere(sc.nextLine());

                    System.out.print("Nom matiere : ");
                    mModif.setNomMatiere(sc.nextLine());

                    System.out.print("Coefficient : ");
                    mModif.setCoefficient(sc.nextDouble());
                    sc.nextLine();

                    System.out.print("Semestre : ");
                    mModif.setSemestre(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Volume horaire : ");
                    mModif.setVolumeHoraire(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Id enseignant : ");
                    mModif.setIdEnseignant(sc.nextInt());
                    sc.nextLine();

                    dao.modifierMatiere(mModif);
                    break;

                case 5:
                    System.out.print("Id matiere a supprimer : ");
                    int idSupp = sc.nextInt();
                    sc.nextLine();

                    dao.supprimerMatiere(idSupp);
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
