package model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

@Component
public class ComputerAssembler {
    private final CompatibilityChecker checker;

    @Autowired
    public ComputerAssembler(CompatibilityChecker checker) {
        this.checker = checker;
    }

    public List<Computer> assembleAllConfigurations(List<HardwareComponent> components) {
        List<Computer> result = new ArrayList<>();
        ConfigurationGenerator gen = new ConfigurationGenerator(components);

        for (Computer computer : gen) {
            if (!isCompatible(computer)) {
                continue;
            }
            if (computer.isValid()) {
                result.add(computer);
            }
        }
        return result;
    }

    private boolean isCompatible(Computer computer) {
        CPU cpu = computer.getCpu();
        GPU gpu = computer.getGpu();
        Motherboard mb = computer.getMotherboard();
        RAM ram = computer.getRam();

        if (cpu != null && mb != null) {
            if (!checker.areCompatible(cpu, mb)) return false;
        }
        if (ram != null && mb != null) {
            if (!checker.areCompatible(ram, mb)) return false;
        }
        if (gpu != null && mb != null) {
            if (!checker.areCompatible(gpu, mb)) return false;
        }
        return true;
    }
}
