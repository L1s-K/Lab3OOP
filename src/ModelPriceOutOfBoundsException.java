public class ModelPriceOutOfBoundsException extends RuntimeException {
    public ModelPriceOutOfBoundsException(int message){
        super("Цена не может быть отрицательной: " +message+" !");
    }
}