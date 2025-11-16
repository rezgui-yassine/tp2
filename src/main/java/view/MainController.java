
package view;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import model.Stats;
import service.Simulator;

public class MainController {

    @FXML private Button btnStart;
    @FXML private Label lblResult;

    private final Simulator simulator = new Simulator();

    @FXML
    private void onStart() {
        Stats result = simulator.runSimulation();
        lblResult.setText("Result: " + result.getValue());
    }
}
