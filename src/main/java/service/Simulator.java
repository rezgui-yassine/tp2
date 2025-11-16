
package service;

import model.Stats;
import java.util.Random;

public class Simulator {

    public Stats runSimulation() {
        Random random = new Random();
        int result = random.nextInt(100);
        return new Stats(result);
    }
}
