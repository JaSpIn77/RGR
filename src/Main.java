import controller.GasBurnerController;
import model.TemperatureSensor;
import view.BurnerPanel;
import view.MainWindow;
import view.TemperatureDisplay;
import view.TemperaturePanel;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::createAndShowGui);
    }

    private static void createAndShowGui() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {

        }

        TemperatureSensor sensor = new TemperatureSensor(21.0, 15.0, 27.0);

        GasBurnerController burnerController = new GasBurnerController();
        TemperatureDisplay display = new TemperatureDisplay();
        BurnerPanel burnerPanel = new BurnerPanel(burnerController);
        TemperaturePanel temperaturePanel = new TemperaturePanel(sensor.getTemperature());


        sensor.addObserver(burnerController);
        sensor.addObserver(display);
        sensor.addObserver(burnerPanel);
        sensor.addObserver(temperaturePanel);

        MainWindow window = new MainWindow(sensor, burnerPanel, temperaturePanel);
        window.setVisible(true);
    }
}
