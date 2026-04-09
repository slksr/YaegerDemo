package nl.han.slksr.scenes;

import com.github.hanyaeger.api.scenes.StaticScene;
import nl.han.slksr.models.Speler;

public class FirstScene extends StaticScene {
    @Override
    public void setupScene() {

    }

    @Override
    public void setupEntities() {
        Speler speler = new Speler("Speler");
        Speler speler1  = new Speler("Speler 1");

        System.out.println("Speler: " + speler.getSpelerNaam());
        System.out.println("Speler 1: " + speler1.getSpelerNaam());
        System.out.println("Speler aantal: " + Speler.getAantalSpelers());

    }
}
