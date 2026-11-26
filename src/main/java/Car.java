public class Car {
    private final String name;
    private final Engine engine;
    public Car(String name, String model, int horsepower) {
        this.name = name; this.engine = new Engine(model, horsepower);
    }
    public void showInformation() {
        System.out.println("Car: " + name + "\nEngine: " + engine.getModel() + "\nHorsepower: " + engine.getHorsepower());
    }
}
