package view;

import model.TemperatureSensor;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.BorderLayout;

public class MainWindow extends JFrame {

    private static final int CYCLE_STEPS = 30;
    private static final int STEP_DELAY_MS = 500;

    private final TemperatureSensor sensor;
    private final JButton startButton = new JButton("Запустить цикл");
    private final Timer cycleTimer;
    private int step;

    public MainWindow(TemperatureSensor sensor, BurnerPanel burnerPanel, TemperaturePanel temperaturePanel) {
        super("Газовая горелка");
        this.sensor = sensor;

        cycleTimer = new Timer(STEP_DELAY_MS, e -> makeStep());
        cycleTimer.setInitialDelay(0);
        startButton.addActionListener(e -> startCycle());

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        buttonPanel.add(startButton);

        setLayout(new BorderLayout());
        add(temperaturePanel, BorderLayout.NORTH);
        add(burnerPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setResizable(false);
        setLocationRelativeTo(null);
    }

    private void startCycle() {
        step = 0;
        startButton.setEnabled(false);
        startButton.setText("Цикл выполняется");
        cycleTimer.start();
    }

    private void makeStep() {
        sensor.measureTemperature();
        step++;
        if (step >= CYCLE_STEPS) {
            cycleTimer.stop();
            startButton.setText("Запустить цикл");
            startButton.setEnabled(true);
        }
    }
}
