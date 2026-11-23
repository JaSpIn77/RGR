public class GasBurnerController implements TemperatureObserver {

    private static final double TURN_ON_TEMPERATURE = 20.0;
    private static final double TURN_OFF_TEMPERATURE = 22.0;
    private static final double HYSTERESIS = 0.5;

    private boolean burnerOn = false;

    @Override
    public void update(double temperature) {
        if (!burnerOn && temperature < TURN_ON_TEMPERATURE - HYSTERESIS) {
            turnOn(temperature);
        } else if (burnerOn && temperature > TURN_OFF_TEMPERATURE + HYSTERESIS) {
            turnOff(temperature);
        }
    }

    private void turnOn(double temperature) {
        burnerOn = true;
        System.out.printf(
                "Температура: %.2f °C -> ГАЗОВАЯ ГОРЕЛКА ВКЛЮЧЕНА%n",
                temperature
        );
    }

    private void turnOff(double temperature) {
        burnerOn = false;
        System.out.printf(
                "Температура: %.2f °C -> ГАЗОВАЯ ГОРЕЛКА ОТКЛЮЧЕНА%n",
                temperature
        );
    }

    public boolean isBurnerOn() {
        return burnerOn;
    }
}
