package nl.han.slksr;

import com.github.hanyaeger.api.YaegerGame;
import nl.han.slksr.scenes.FirstScene;

public class YaegerDemo extends YaegerGame {
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void setupGame() {
        setGameTitle("Yaeger Demo");
    }

    @Override
    public void setupScenes() {
        addScene(0, new FirstScene());
    }
}
