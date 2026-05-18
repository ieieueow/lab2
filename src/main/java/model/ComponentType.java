package model;

public enum ComponentType {
    CPU("Процессор"),
    GPU("Видеокарта"),
    MOTHERBOARD("Материнская плата"),
    RAM("Оперативная память");

    private String rusName;

    ComponentType(String rusName) {
        this.rusName = rusName;
    }

    public String getRusName() {
        return rusName;
    }
}
