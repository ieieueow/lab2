package model;

import org.springframework.stereotype.Component;

@Component("budgetFactory")
public class BudgetFactory implements ComponentFactory {
    @Override
    public CPU createCPU() {
        return new CPU("CPU-002", "Ryzen 5 5600G", Manufacturer.AMD, 6, 3.9, SocketType.AM4);
    }
    @Override
    public GPU createGPU() {
        return new GPU("GPU-002", "GTX 1660", Manufacturer.NVIDIA, 6, PCIeVersion.V3_0);
    }

    @Override
    public Motherboard createMotherboard() {
        return new Motherboard("MB-002", "B550M", Manufacturer.MSI,
                SocketType.AM4, "B550", PCIeVersion.V4_0, RAMType.DDR4);
    }
    @Override
    public RAM createRAM() {
        return new RAM("RAM-002", "DDR4 16GB", Manufacturer.KINGSTON, 16, RAMType.DDR4);
    }
}
