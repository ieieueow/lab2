package model;

public enum Manufacturer {
    INTEL("Intel"),
    AMD("AMD"),
    NVIDIA("NVIDIA"),
    GIGABYTE("Gigabyte"),
    MSI("MSI"),
    CORSAIR("Corsair"),
    KINGSTON("Kingston");

    private String name;

    Manufacturer(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public static Manufacturer fromString(String s) {
        for (Manufacturer m : values()) {
            if (m.name.equalsIgnoreCase(s) || m.toString().equalsIgnoreCase(s)) {
                return m;
            }
        }
        return null;
    }
}
