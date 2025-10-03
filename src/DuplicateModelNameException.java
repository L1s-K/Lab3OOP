class DuplicateModelNameException extends Exception {
    public DuplicateModelNameException(String message) {
        super("Модель с названием "+message+" уже существует!");
    }
}