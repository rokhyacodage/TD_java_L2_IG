package Exo1;

import java.util.Scanner;

public class Main2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double[] notes = new  double[5];
        double Somme = 0;

        for (int i = 0; i < notes.length; i++){
            System.out.println("Note " + (i+ 1) + "; ");
            notes[i] = sc.nextDouble();
            Somme += notes[i];
        }
        double moyenne =Somme / notes.length;
        double meilleur =notes[0];
        for (int i = 1; i< notes.length; i ++){
            if (notes[i]> meilleur) meilleur =notes[i];
        }
        System.out.println("Moyenne :" + moyenne);
        System.out.println("Meilleur note :" + meilleur);
    }
}
