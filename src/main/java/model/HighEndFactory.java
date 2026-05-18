package model;

import org.springframework.stereotype.Component;

@Component("highEndFactory")
public class HighEndFactory implements ComponentFactory {

    @Override
    public CPU createCPU() {
        return new CPU("CPU-001", "Core i9-14900K", Manufacturer.INTEL, 24, 6.0, SocketType.LGA1700);
    }

    @Override
    public GPU createGPU() {
        return new GPU("GPU-001", "RTX 4090", Manufacturer.NVIDIA, 24, PCIeVersion.V5_0);
    }

    @Override
    public Motherboard createMotherboard() {
        return new Motherboard("MB-001", "Z790 AORUS", Manufacturer.GIGABYTE,
                SocketType.LGA1700, "Z790", PCIeVersion.V5_0, RAMType.DDR5);
    }

    @Override
    public RAM createRAM() {
        return new RAM("RAM-001", "DDR5 32GB", Manufacturer.CORSAIR, 32, RAMType.DDR5);
    }
}
