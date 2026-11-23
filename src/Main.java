public class Main {

    public static void main(String[] args) throws InterruptedException {
        TemperatureSensor sensor = new TemperatureSensor(21.0, 15.0, 27.0);

        GasBurnerController burnerController = new GasBurnerController();
        TemperatureDisplay display = new TemperatureDisplay();

        sensor.addObserver(burnerController);
        sensor.addObserver(display);

        System.out.println("Начало моделирования работы газовой горелки");

        for (int i = 0; i < 30; i++) {
            sensor.measureTemperature();
            Thread.sleep(500);
        }

        System.out.println("Моделирование завершено");
    }
}