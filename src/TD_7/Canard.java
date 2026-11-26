package TD_7;

public class Canard implements Volant,Nageur{


    @Override
    public String Nager() {
        return "le Canard Nage sur L`eau";
    }

    @Override
    public String Voler() {
        return "le Canard vole en battant des ailes";
    }
}
