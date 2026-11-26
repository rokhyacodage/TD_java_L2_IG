package Random;

import java.util.Random;
import java.util.Scanner;

public class Devinette {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int essai;
        int cpt =0;
        int maxEssai =5;
        Random random =new Random();
        int nombreSecret = random.nextInt(100)+1;
        do {
         System.out.println("donne un nombre entre  0 et 100");
         essai =sc.nextInt();
         if (essai>nombreSecret) {
             System.out.println("Trop grand");
         }else if (essai<nombreSecret) {
             System.out.println("Trop petit");
         }else {
             System.out.println("Bravo vous avez trouve !!!!");
             break;
         }
         cpt++;
        }while (cpt<maxEssai);
        if (cpt==maxEssai) {
            System.out.println("Desole vous avez echuoue !!!!!!!!!!!!");
        }
    }
}
