package model;

import java.util.ArrayList;
import java.util.List;

public class CompositeCompatibilityChecker implements CompatibilityChecker {
    private List<CompatibilityChecker> checkers = new ArrayList<>();

    public void addChecker(CompatibilityChecker checker) {
        checkers.add(checker);
    }

    @Override
    public boolean areCompatible(HardwareComponent c1, HardwareComponent c2) {
        for (CompatibilityChecker ch : checkers) {
            if (!ch.areCompatible(c1, c2)) {
                return false;
            }
        }
        return true;
    }
}
