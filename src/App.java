
import java.io.*;
import java.util.Arrays;

public class App {

    public static void main(String[] args) {

        Vehicle v = new Motorcycle("testV", 5);
        try {
            System.out.println("Тест для File I/O stream");
            System.out.println("До потока");
            VehicleFactory.displayModels(v);
            System.out.println();

            FileOutputStream fOutputStream = new FileOutputStream("testFile");
            VehicleFactory.outputVehicle(v, fOutputStream);
            fOutputStream.close();

            System.out.println("Считывание файла");
            FileInputStream fInputStream = new FileInputStream("testFile");

            Vehicle vRestored = VehicleFactory.inputVehicle(fInputStream);
            VehicleFactory.displayModels(vRestored);
            fInputStream.close();

            System.out.println();
            System.out.println("Тест для File reader/writer");
            VehicleFactory.displayModels(v);
            System.out.println();
            System.out.println("Запись в файл");

            FileWriter fWriter = new FileWriter("testFile2");

            VehicleFactory.writeVehicle(v, fWriter);
            fWriter.close();
            FileReader fReader = new FileReader("testFile2");
            Vehicle vRestored2 = VehicleFactory.readVehicle(fReader);
            fReader.close();
            VehicleFactory.displayModels(vRestored2);
            System.out.println();
            System.out.println("Тест для System I/O");
            PrintWriter pw = new PrintWriter(System.out);
            VehicleFactory.writeVehicle(v, pw);// украдено из интернета и не понятно как по другому, потому что VehicleFactory.outputVehicle(v, System.out) выдаёт не пойми что
            

            System.out.println();
            System.out.println("Тест для сериализации");
            System.out.println("До ");
            VehicleFactory.displayModels(v);
            ObjectOutputStream oOutputStream = new ObjectOutputStream(new FileOutputStream("testSerialize.ser"));
            oOutputStream.writeObject(v);
            oOutputStream.close();

            System.out.println("После");
            ObjectInputStream oInputStream = new ObjectInputStream(new FileInputStream("testSerialize.ser"));
            Vehicle vSerialized = (Vehicle) oInputStream.readObject();
            oInputStream.close();
            VehicleFactory.displayModels(vSerialized);

            if(v.getBrand().equals(vSerialized.getBrand()) && Arrays.equals(v.getAllModels(), vSerialized.getAllModels()) && Arrays.equals(v.getAllPrices(), vSerialized.getAllPrices())){
                System.out.println("Названия брендов, моделей и их цены совпадают!");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }
}
