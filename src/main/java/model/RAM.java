package model;

public class RAM extends HardwareComponent {
    private int capacity;
    private RAMType ramType;

    public RAM(String id, String name, Manufacturer manufacturer, int capacity, RAMType ramType) {
        super(id, name, manufacturer);
        this.capacity = capacity;
        this.ramType = ramType;
    }

    @Override
    public ComponentType getType() { return ComponentType.RAM; }

    @Override
    public String getCompatibilityKey() { return ramType.getName(); }

    public int getCapacity() { return capacity; }
    public RAMType getRamType() { return ramType; }

    @Override
    public String getCompatibilityInfo() {
        return "Тип: " + ramType.getName() + ", объём: " + capacity + "GB, производитель: " + manufacturer.getName();
    }

    @Override
    public void displayInfo() {
        System.out.println("  RAM: " + getName() + " (" + manufacturer.getName()
                + ", " + capacity + "GB " + ramType.getName() + ")");
        System.out.println("       Совместимость: " + getCompatibilityInfo());
    }
}
