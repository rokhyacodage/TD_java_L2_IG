package Lanacim;

public class LaTempérature {
    public static void main(String[] args) {
        double[]temperatures = {28.5,31.0,27.5,33.0,29.5,26.0,30.5};
        String[] jours ={"Lundi","Mardi","Mercredi","Jeudi","Vendredi","Samedi","Dimanche"};
        int Somme=0;
        for (int i= 0; i< temperatures.length;i++); {
            Somme += temperatures[1];}
        double moyenne = Somme /temperatures.length;
        System.out.println("temperatures moyenne : "+ moyenne +"temperatures");
        double max = temperatures[0];
        double min = temperatures[0];
        for (int i =1 ; i< temperatures.length; i++) {
            if (temperatures[i]> min)
                min =temperatures[i];


        }
    }


}
