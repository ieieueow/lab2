package model;

public enum PCIeVersion {
    V3_0("3.0"),
    V4_0("4.0"),
    V5_0("5.0");

    private String version;

    PCIeVersion(String v) {
        this.version = v;
    }

    public String getVersion() {
        return version;
    }

    public static PCIeVersion fromString(String s) {
        for (PCIeVersion p : values()) {
            if (p.version.equals(s)) {
                return p;
            }
        }
        return V4_0;
    }
}
