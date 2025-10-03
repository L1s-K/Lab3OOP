
import java.io.*;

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

    public static void outputVehicle(Vehicle v, OutputStream out) throws IOException {

        DataOutputStream outData = new DataOutputStream(out);

        byte[] classNameByte = v.getClass().getName().getBytes();
        outData.writeInt(classNameByte.length);
        outData.write(classNameByte);

        byte[] brandNameByte = v.getBrand().getBytes();
        outData.writeInt(brandNameByte.length);
        outData.write(brandNameByte);

        int length = v.getModelsLength();

        outData.writeInt(length);

        String[] models = v.getAllModels();
        int[] prices = v.getAllPrices();
        byte[] modelsByte;

        for (int i = 0; i < length; i++) {
            modelsByte = models[i].getBytes();
            outData.writeInt(modelsByte.length);
            outData.write(modelsByte);
            outData.writeInt(prices[i]);
        }

        outData.flush();
        outData.close();
    }

    public static Vehicle inputVehicle(InputStream in) throws IOException, DuplicateModelNameException {

        DataInputStream inData = new DataInputStream(in);

        int classByteLength = inData.readInt();
        byte[] classByteName = new byte[classByteLength];
        inData.readFully(classByteName);
        String classString = new String(classByteName);

        int brandByteLength = inData.readInt();
        byte[] brandByteName = new byte[brandByteLength];
        inData.readFully(brandByteName);
        String brandString = new String(brandByteName);

        int length = inData.readInt();

        Vehicle v;
        if (classString.equals("Car")) {
            v = new Car(brandString, 0);
        } else {
            v = new Motorcycle(brandString, 0);
        }


        int modelByteLength;
        byte[] modelByteName;
        String modelString;
        for (int i = 0; i < length; i++) {
            modelByteLength = inData.readInt();
            modelByteName = new byte[modelByteLength];
            inData.readFully(modelByteName);
            modelString = new String(modelByteName);
            v.addNewModel(modelString, inData.readInt());
        }

        return v;
    }

    public static void writeVehicle(Vehicle v, Writer out) {
        PrintWriter pWriter = new PrintWriter(out);

        pWriter.println(v.getClass().getName());
        pWriter.println(v.getBrand());
        int length = v.getModelsLength();
        pWriter.println(length);

        String[] models = v.getAllModels();
        int[] prices = v.getAllPrices();

        for(int i = 0; i < length; i++){
            pWriter.println(models[i]);
            pWriter.println(prices[i]);
        }

        pWriter.flush();
        pWriter.close();
    }

    public static Vehicle readVehicle (Reader in) throws IOException, DuplicateModelNameException{

        StreamTokenizer sTokenizer = new StreamTokenizer(in);

        sTokenizer.nextToken();
        String className = sTokenizer.sval;
        
        sTokenizer.nextToken();
        String brand = sTokenizer.sval;
        
        sTokenizer.nextToken();
        int length = (int)sTokenizer.nval;
        Vehicle v;
        if(className.equals("Car")){
            v = new Car(brand,0);
        }
        else{
            v = new Motorcycle(brand, 0);
        }

        for (int i = 0; i < length; i++) {
            sTokenizer.nextToken();
            String modelName = sTokenizer.sval;
            sTokenizer.nextToken();
            int price = (int)sTokenizer.nval;
            v.addNewModel(modelName, price);
        }

        return v;

    }
}
