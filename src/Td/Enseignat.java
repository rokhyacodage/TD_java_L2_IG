package Td;

public class Enseignat extends Personne  {

        private String matiere;

        public Enseignat(String nom, String prenom, String matiere) {
            super(nom, prenom);
            this.matiere = matiere;
        }

        public String getNom() { return super.getNom(); }
        public String getMatiere() { return matiere; }
        public void setMatiere(String matiere) { this.matiere = matiere; }

        @Override
        public String toString() {
            return "Enseignat: " + super.getNom() + " " + super.getPrenom() + " - Matiere: " + matiere;
        }
    }