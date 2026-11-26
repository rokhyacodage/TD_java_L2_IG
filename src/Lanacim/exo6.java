package Lanacim;

public class exo6 {
    public static void main(String[] args){
                double[]temperatures = {28.5,31.0,27.5,33.0,29.5,26.0,30.5};
        String[] jours ={"Lundi","Mardi","Mercredi","Jeudi","Vendredi","Samedi","Dimanche"};

        System.out.println("De dimanch a lundi:");
        for (int i = jours.length-1;i>=0;i--){
            System.out.println(jours[i] +": " + temperatures[i] );
        }
    }
}
