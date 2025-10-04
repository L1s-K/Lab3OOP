
import java.io.Serializable;
import java.util.Arrays;
import java.util.Random;

public class Car implements Vehicle, Serializable {

    private String carBrand;

    private Model[] models;

    @Override
    public String getBrand() {
        return carBrand;
    }

    @Override
    public void setBrand(String CarBrand) {
        this.carBrand = CarBrand;
    }

    public Car(String carBrand, int numberOfModels) {
        this.carBrand = carBrand;
        Random random = new Random();
        models = new Model[numberOfModels];

        for (int i = 0; i < numberOfModels; i++) {
            models[i] = new Model("model" + i, random.nextInt(1000) + 500);
        }

    }

    @Override
    public void modelNameChange(String oldName, String newName) throws NoSuchModelNameException, DuplicateModelNameException {
        int oldID = -1;

        for (int i = 0; i < models.length; i++) {
            if (models[i].name.equals(oldName)) {
                oldID = i;
            }

            if (models[i].name.equals(newName)) {
                throw new DuplicateModelNameException(newName);
            }
        }
        if (oldID == -1) {
            throw new NoSuchModelNameException(newName);
        }
        models[oldID].name = newName;

    }

    @Override
    public String[] getAllModels() {
        String[] result = new String[models.length];
        for (int i = 0; i < models.length; i++) {
            result[i] = models[i].name;
        }
        return result;
    }

    @Override
    public int getPriceByModel(String model) throws NoSuchModelNameException {
        int iD = isModelExist(model);
        if (iD == -1) {
            throw new NoSuchModelNameException(model);
        }
        int result = models[iD].price;
        return result;
    }

    @Override
    public void setPriceByModel(String model, int price) throws NoSuchModelNameException {
        if (price < 0) {
            throw new ModelPriceOutOfBoundsException(price);
        }

        int iD = isModelExist(model);
        if (iD == -1) {
            throw new NoSuchModelNameException(model);
        }

        models[iD].price = price;

    }

    @Override
    public int[] getAllPrices() {
        int[] result = new int[models.length];
        for (int i = 0; i < models.length; i++) {
            result[i] = models[i].price;
        }
        return result;
    }

    @Override
    public void addNewModel(String model, int price) throws DuplicateModelNameException {
        if (price < 0) {
            throw new ModelPriceOutOfBoundsException(price);
        }

        int iD = isModelExist(model);
        if (iD != -1) {
            throw new DuplicateModelNameException(model);
        }

        models = Arrays.copyOf(models, models.length + 1);//2
        models[models.length - 1] = new Model(model, price);
    }

    @Override
    public void delModel(String model) throws NoSuchModelNameException {
        int iD = isModelExist(model);
        if (iD == -1) {
            throw new NoSuchModelNameException(model);
        }

        System.arraycopy(models, iD + 1, models, iD, models.length - iD - 1);//2
        models = Arrays.copyOf(models, models.length - 1);
    }

    @Override
    public int getModelsLength() {
        return models.length;
    }

    private int isModelExist(String name) {//index
        int result = -1;
        for (int i = 0; i < models.length; i++) {
            if (models[i].name.equals(name)) {
                result = i;
            }
        }
        return result;
    }

    private class Model implements Serializable {

        private String name;

        private int price = 0;

        private Model(String name, int price) {
            this.name = name;
            this.price = price;
        }

    }
}
