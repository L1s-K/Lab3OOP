
public class App {

    public static void main(String[] args) {

        Vehicle car = new Car("testCar", 5);
        try {
            System.out.println("До изменений:");
            VehicleFactory.displayModels(car);

            car.delModel("model1");
            car.modelNameChange("model0", "model50");
            car.setPriceByModel("model3", 1234);
            car.addNewModel("model4", 4321);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        System.out.println("После изменений:");
        VehicleFactory.displayModels(car);
        System.out.println(VehicleFactory.avgPrice(car));
    }
}
