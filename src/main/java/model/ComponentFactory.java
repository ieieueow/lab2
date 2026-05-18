package model;

public interface ComponentFactory {
    CPU createCPU();
    GPU createGPU();
    Motherboard createMotherboard();
    RAM createRAM();
}
