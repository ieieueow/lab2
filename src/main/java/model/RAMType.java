package model;

public enum RAMType {
    DDR4("DDR4"),
    DDR5("DDR5");

    private String name;
    RAMType(String name) { this.name = name; }
    public String getName() { return name; }
    public static RAMType fromString(String s) {
        for (RAMType rt : values()) {
            if (rt.name.equalsIgnoreCase(s)) return rt;
        }
        return null;
    }
}
