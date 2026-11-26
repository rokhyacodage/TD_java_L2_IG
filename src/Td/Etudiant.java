package Td;

import java.util.ArrayList;

public class Etudiant extends Personne {

        private String matricul;
        private ArrayList<Note> notes = new ArrayList<>();

        public Etudiant(String nom, String prenom, String matricul) {
            super(nom, prenom);
            this.matricul = matricul;
        }
        public Etudiant(String nom, String prenom) { super(nom, prenom); }

        public String getMatricul() { return matricul; }
        public void setMatricul(String m) { this.matricul = m; }

        @Override
        public String nomComplet() {
            return super.nomComplet() + " matricul: " + matricul;
        }

        public void ajouteNotes(Note note) { notes.add(note); }

        public double moyenne() {
            if(notes.isEmpty()) return 0;
            double s=0; for(Note n: notes) s+=n.getValeur();
            return s/notes.size();
        }

        public String mention() {
            double m = moyenne();
            if(m>=16) return "Tres Bien";
            if(m>=14) return "Bien";
            if(m>=12) return "Assez Bien";
            if(m>=10) return "Passable";
            return "Ajourne";
        }

        public void affichageBulletin(){
            System.out.println("********** Bulletin De Note **********");
            System.out.printf("** %s **%n",nomComplet().toUpperCase());
            System.out.println("***************************************");
            for(Note n : notes){
                System.out.printf("\t\t%-35s %n",n);
            }
            System.out.println(" Moyenne : "+moyenne());
            System.out.println(" Mention : "+mention().toUpperCase()+"\n");
            System.out.println("***************************************");
        }
    }