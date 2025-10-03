
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;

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
            VehicleFactory.writeVehicle(v, new PrintWriter(System.out));// украдено из интернета и не понятно как по другому, потому что VehicleFactory.outputVehicle(v, System.out) выдаёт не пойми что

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }
}
