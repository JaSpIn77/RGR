package view;

import model.TemperatureObserver;

public class TemperatureDisplay implements TemperatureObserver {

    @Override
    public void update(double temperature) {
        System.out.printf("Текущая температура: %.2f °C%n", temperature);
    }
}
