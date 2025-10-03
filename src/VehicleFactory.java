
public class VehicleFactory {

    public static double avgPrice(Vehicle vehicleRange) {
        double result = 0;
        int[] prices = vehicleRange.getAllPrices();
        for (int i = 0; i < vehicleRange.getModelsLength(); i++) {
            result += prices[i];
        }
        result /= vehicleRange.getModelsLength();
        return result;
    }

    public static void displayModels(Vehicle vehicleRange) {
        String[] names = vehicleRange.getAllModels();
        int[] prices = vehicleRange.getAllPrices();

        System.out.println(vehicleRange.getBrand());
        for (int i = 0; i < vehicleRange.getModelsLength(); i++) {
            System.out.println(names[i] + ": " + prices[i]);
        }
    }

    
}
