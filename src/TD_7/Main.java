package TD_7;

public class Main {
    public static void fairVoler(Volant v) {
        System.out.println(v.Voler());
    }

    public static void main(String[] args) {
        Avion Avion = new Avion();
        Canard Canard = new Canard();

        fairVoler(Canard);
        fairVoler(Avion);
        System.out.println(Canard.Nager());
    }

}
