package Exo1;

import javax.xml.transform.Source;

public class Table3 {
    public static void main(String[] args){
        int[] tb={12,15,8,17,10};
        int Somme=0;
        double moy;
        for (int i=0;i< tb.length;i++){
            Somme+=tb[i];
        }
        moy = Somme / tb.length;
        System.out.println("la moyenne est ="+moy);
    }
}
