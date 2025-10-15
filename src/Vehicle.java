
import java.io.Serializable;


    public interface Vehicle extends Serializable{

    String getBrand();

    void setBrand(String CarBrand);

    void modelNameChange(String oldName, String newName) throws NoSuchModelNameException, DuplicateModelNameException;

    String[] getAllModels();

    int getPriceByModel(String model) throws NoSuchModelNameException;

    void setPriceByModel(String model, int price) throws NoSuchModelNameException;

    int[] getAllPrices();

    void addNewModel(String model, int price) throws DuplicateModelNameException;

    void delModel(String model) throws NoSuchModelNameException;

    int getModelsLength();
}
