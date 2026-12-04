package view;

import model.TemperatureObserver;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;


public class TemperaturePanel extends JPanel implements TemperatureObserver {

    private final JLabel valueLabel = new JLabel("", SwingConstants.CENTER);

    public TemperaturePanel(double initialTemperature) {
        setLayout(new BorderLayout());

        valueLabel.setFont(new Font(Font.MONOSPACED, Font.BOLD, 36));
        valueLabel.setForeground(Color.BLACK);
        valueLabel.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        add(valueLabel, BorderLayout.CENTER);

        showTemperature(initialTemperature);
    }

    @Override
    public void update(double temperature) {
        showTemperature(temperature);
    }

    private void showTemperature(double temperature) {
        valueLabel.setText(String.format("%.2f °C", temperature));
    }
}

