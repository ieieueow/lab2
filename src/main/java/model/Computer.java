package model;

public class Computer {
    private CPU cpu;
    private GPU gpu;
    private Motherboard motherboard;
    private RAM ram;

    private Computer(Builder builder) {
        this.cpu = builder.cpu;
        this.gpu = builder.gpu;
        this.motherboard = builder.motherboard;
        this.ram = builder.ram;
    }

    public CPU getCpu() { return cpu; }
    public GPU getGpu() { return gpu; }
    public Motherboard getMotherboard() { return motherboard; }
    public RAM getRam() { return ram; }

    public boolean isValid() {
        return cpu != null && motherboard != null && ram != null;
    }

    public void displayConfiguration() {
        System.out.println("=== Computer Configuration ===");
        if (cpu != null) cpu.displayInfo();
        if (gpu != null) gpu.displayInfo();
        if (motherboard != null) motherboard.displayInfo();
        if (ram != null) ram.displayInfo();
        System.out.println("===============================");
    }

    // паттерн Builder для сборки компьютера
    public static class Builder {
        private CPU cpu;
        private GPU gpu;
        private Motherboard motherboard;
        private RAM ram;

        public Builder setCpu(CPU cpu) {
            this.cpu = cpu;
            return this;
        }

        public Builder setGpu(GPU gpu) {
            this.gpu = gpu;
            return this;
        }

        public Builder setMotherboard(Motherboard motherboard) {
            this.motherboard = motherboard;
            return this;
        }

        public Builder setRam(RAM ram) {
            this.ram = ram;
            return this;
        }

        public Computer build() {
            Computer comp = new Computer(this);
            if (!comp.isValid()) {
                throw new IllegalStateException("Нужны CPU, материнская плата и RAM");
            }
            return comp;
        }
    }
}
