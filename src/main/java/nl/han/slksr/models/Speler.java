package nl.han.slksr.models;

public class Speler {
    private final String spelerNaam;
    private static int aantalSpelers = 0;

    public Speler(String spelerNaam) {
        this.spelerNaam = spelerNaam;
        aantalSpelers++;
    }

    public static int getAantalSpelers() {
        return aantalSpelers;
    }

    public String getSpelerNaam() {

        return spelerNaam;

    }
}
