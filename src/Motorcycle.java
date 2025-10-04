
import java.io.Serializable;
import java.util.Random;

public class Motorcycle implements Vehicle, Serializable {

    private String motorcycleBrand;
    private int size = 0;
    private Model head;
    private transient  long lastModified;

    {
        lastModified = System.currentTimeMillis();
    }

    private void updateLastModified() {
        lastModified = System.currentTimeMillis();
    }

    @Override
    public String getBrand() {
        return motorcycleBrand;
    }

    @Override
    public void setBrand(String name) {
        motorcycleBrand = name;
        updateLastModified();
    }

    public Motorcycle(String motorcycleBrand, int numberOfModels) {
        this.motorcycleBrand = motorcycleBrand;
        size = numberOfModels;
        head = new Model();
        head.next = head;
        head.prev = head;

        Random random = new Random();

        for (int i = 0; i < numberOfModels; i++) {
            Model modelToCreate = new Model("model" + i, random.nextInt(1000) + 500);
            modelToCreate.next = head;
            modelToCreate.prev = head.prev;
            head.prev.next = modelToCreate;
            head.prev = modelToCreate;
        }

    }

    @Override
    public void modelNameChange(String oldName, String newName) throws NoSuchModelNameException, DuplicateModelNameException {
        Model oldModel = isModelExist(oldName);
        Model newModel = isModelExist(newName);
        if (oldModel == null) {
            throw new NoSuchModelNameException(oldName);
        }
        if (newModel != null) {
            throw new DuplicateModelNameException(newName);
        }
        oldModel.name = newName;
        updateLastModified();
    }

    @Override
    public String[] getAllModels() {
        Model pointer = head.next;
        String[] result = new String[size];
        int i = 0;
        while (pointer != head) {
            result[i] = pointer.name;
            pointer = pointer.next;
            i++;
        }
        return result;
    }

    @Override
    public int getPriceByModel(String model) throws NoSuchModelNameException {
        Model oldModel = isModelExist(model);
        if (oldModel == null) {
            throw new NoSuchModelNameException(model);
        }
        return oldModel.price;
    }

    @Override
    public void setPriceByModel(String model, int price) throws NoSuchModelNameException {
        if (price < 0) {
            throw new ModelPriceOutOfBoundsException(price);
        }
        Model oldModel = isModelExist(model);
        if (oldModel == null) {
            throw new NoSuchModelNameException(model);
        }
        oldModel.price = price;
        updateLastModified();
    }

    @Override
    public int[] getAllPrices() {
        int[] result = new int[size];
        int i = 0;
        Model pointer = head.next;
        while (pointer != head) {
            result[i] = pointer.price;
            i++;
            pointer = pointer.next;
        }
        return result;

    }

    @Override
    public void addNewModel(String model, int price) throws DuplicateModelNameException {
        if (price < 0) {
            throw new ModelPriceOutOfBoundsException(price);
        }
        Model newModel = isModelExist(model);
        if (newModel != null) {
            throw new DuplicateModelNameException(model);
        }

        newModel = new Model(model, price);
        newModel.next = head;
        newModel.prev = head.prev;
        head.prev.next = newModel;
        head.prev = newModel;
        size++;
        updateLastModified();
    }

    @Override
    public void delModel(String model) throws NoSuchModelNameException {
        Model oldModel = isModelExist(model);
        if (oldModel == null) {
            throw new NoSuchModelNameException(model);
        }
        oldModel.prev.next = oldModel.next;
        oldModel.next.prev = oldModel.prev;
        size--;
        updateLastModified();
    }

    @Override
    public int getModelsLength() {
        return size;
    }

    private Model isModelExist(String name) {//Model null
        boolean flag = true;
        Model result = null;
        Model pointer = head.next;
        while (pointer != head && flag) {
            if (pointer.name.equals(name)) {
                result = pointer;
                flag = false;
            }
            pointer = pointer.next;
        }
        return result;
    }

    private class Model implements Serializable {

        String name = null;
        int price = 0;
        Model prev = null;
        Model next = null;

        private Model() {

        }

        private Model(String name, int price) {
            this.name = name;
            this.price = price;
        }

    }
}
