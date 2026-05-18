package model;

public class GPU extends HardwareComponent {
    private int memory;
    private PCIeVersion pcieVersion;

    public GPU(String id, String name, Manufacturer manufacturer, int memory, PCIeVersion pcieVersion) {
        super(id, name, manufacturer);
        this.memory = memory;
        this.pcieVersion = pcieVersion;
    }

    @Override
    public ComponentType getType() { return ComponentType.GPU; }

    @Override
    public String getCompatibilityKey() { return manufacturer.getName(); }

    public int getMemory() { return memory; }
    public PCIeVersion getPcieVersion() { return pcieVersion; }

    @Override
    public String getCompatibilityInfo() {
        return "PCIe " + pcieVersion.getVersion() + ", производитель: " + manufacturer.getName();
    }

    @Override
    public void displayInfo() {
        System.out.println("  GPU: " + getName() + " (" + manufacturer.getName() + ", "
                + memory + "GB VRAM, PCIe " + pcieVersion.getVersion() + ")");
        System.out.println("       Совместимость: " + getCompatibilityInfo());
    }
}
