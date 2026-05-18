package model;

public abstract class HardwareComponent {
    protected String id;
    protected String name;
    protected Manufacturer manufacturer;

    public HardwareComponent(String id, String name, Manufacturer manufacturer) {
        this.id = id;
        this.name = name;
        this.manufacturer = manufacturer;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public Manufacturer getManufacturer() { return manufacturer; }

    public abstract ComponentType getType();
    public abstract String getCompatibilityKey();
    public abstract String getCompatibilityInfo();
    public abstract void displayInfo();

    @Override
    public String toString() {
        return getType().getRusName() + ": " + name + " (" + manufacturer.getName() + ")";
    }
}
