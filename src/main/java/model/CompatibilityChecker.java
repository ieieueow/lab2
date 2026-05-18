package model;

public interface CompatibilityChecker {
    boolean areCompatible(HardwareComponent c1, HardwareComponent c2);
}
