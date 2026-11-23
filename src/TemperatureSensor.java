import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class TemperatureSensor {

    private final List<TemperatureObserver> observers = new ArrayList<>();
    private final Random random = new Random();

    private double temperature;
    private final double minTemperature;
    private final double maxTemperature;

    public TemperatureSensor(double initialTemperature,
                             double minTemperature,
                             double maxTemperature) {
        this.temperature = initialTemperature;
        this.minTemperature = minTemperature;
        this.maxTemperature = maxTemperature;
    }

    public void addObserver(TemperatureObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(TemperatureObserver observer) {
        observers.remove(observer);
    }

    public double getTemperature() {
        return temperature;
    }

    // Изменение температуры — случайный процесс
    public void measureTemperature() {
        double change = (random.nextDouble() * 2 - 1) * 1.5;

        temperature += change;

        if (temperature < minTemperature) {
            temperature = minTemperature;
        } else if (temperature > maxTemperature) {
            temperature = maxTemperature;
        }

        notifyObservers();
    }

    private void notifyObservers() {
        for (TemperatureObserver observer : observers) {
            observer.update(temperature);
        }
    }
}
