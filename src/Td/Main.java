package Td;

import java.util.*;

public class Main {

        public static ArrayList<Etudiant> etudiants = new ArrayList<>();
        public static ArrayList<Enseignat> enseignats = new ArrayList<>();
        public static ArrayList<Personne> personnes = new ArrayList<>();
        static Scanner sc = new Scanner(System.in);

        public static void main(String[] args) {
            int choix;
            do {
                System.out.println("\n--- CRUD ENSEIGNANT ---");
                System.out.println("1- Ajouter (CREATE)");
                System.out.println("2- Afficher (READ)");
                System.out.println("3- Rechercher (READ)");
                System.out.println("4- Modifier (UPDATE)");
                System.out.println("5- Supprimer (DELETE)");
                System.out.println("0- Quitter");
                System.out.print("Choix: ");
                choix = Integer.parseInt(sc.nextLine());

                switch (choix) {
                    case 1: ajouterEnseignant(); break;
                    case 2: afficherEnseignant(); break;
                    case 3: rechercherEnseignant(); break; case 4: modifierEnseignant(); break;
                    case 5: supprimerEnseignant(); break;
                }
            } while (choix != 0);
        }

        // 1. CREATE
        public static void ajouterEnseignant(){
            System.out.print("Nom: "); String nom = sc.nextLine();
            System.out.print("Prenom: "); String prenom = sc.nextLine();
            System.out.print("Matiere: "); String matiere = sc.nextLine();
            Enseignat e = new Enseignat(nom, prenom, matiere);
            enseignats.add(e);
            personnes.add(e);
            System.out.println(">> Ajoute");
        }

        // 2. READ
        public static void afficherEnseignant(){
            if(enseignats.isEmpty()){ System.out.println("Vide"); return; }
            for(Enseignat e : enseignats) System.out.println(e);
        }

        // 3. READ
        public static void rechercherEnseignant(){
            System.out.print("Nom a chercher: "); String nom = sc.nextLine().trim();
            for(Enseignat e : enseignats){
                if(e.getNom().equalsIgnoreCase(nom)){
                    System.out.println("TROUVE: " + e);
                    return;
                }
            }
            System.out.println("Non trouve");
        }

        // 4. UPDATE
        public static void modifierEnseignant(){
            System.out.print("Nom a modifier: "); String nom = sc.nextLine().trim();
            for(Enseignat e : enseignats){
                if(e.getNom().equalsIgnoreCase(nom)){
                    System.out.print("Nouvelle matiere: "); String mat = sc.nextLine();
                    e.setMatiere(mat);
                    System.out.println(">> Modifie");
                    return;
                }
            }
            System.out.println("Non trouve");
        }

        // 5. DELETE
        public static void supprimerEnseignant(){
            System.out.print("Nom a supprimer: "); String nom = sc.nextLine().trim();
            for(int i=0; i<enseignats.size(); i++){
                if(enseignats.get(i).getNom().equalsIgnoreCase(nom)){
                    Enseignat sup = enseignats.remove(i);
                    personnes.remove(sup);
                    System.out.println(">> Supprime");
                    return;
                }
            }
            System.out.println("Non trouve");
        }
    }