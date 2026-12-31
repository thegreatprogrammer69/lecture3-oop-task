package composition;

public class Car {
    private final Engine engine;

    public Car() {
        // The car creates its own engine.
        engine = new Engine();
    }

    public void start() {
        engine.start();
        System.out.println("Car started");
    }
}
