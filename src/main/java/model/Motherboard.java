package model;

public class Motherboard extends HardwareComponent {
    private SocketType socket;
    private String chipset;
    private PCIeVersion pcieVersion;
    private RAMType ramType;

    public Motherboard(String id, String name, Manufacturer manufacturer,
                       SocketType socket, String chipset, PCIeVersion pcieVersion, RAMType ramType) {
        super(id, name, manufacturer);
        this.socket = socket;
        this.chipset = chipset;
        this.pcieVersion = pcieVersion;
        this.ramType = ramType;
    }

    @Override
    public ComponentType getType() { return ComponentType.MOTHERBOARD; }

    @Override
    public String getCompatibilityKey() { return socket.getName(); }

    public SocketType getSocket() { return socket; }
    public PCIeVersion getPcieVersion() { return pcieVersion; }
    public RAMType getRamType() { return ramType; }
    public String getChipset() { return chipset; }

    @Override
    public String getCompatibilityInfo() {
        return "Сокет: " + socket.getName() + ", чипсет: " + chipset
                + ", PCIe: " + pcieVersion.getVersion() + ", RAM: " + ramType.getName()
                + ", производитель: " + manufacturer.getName();
    }

    @Override
    public void displayInfo() {
        System.out.println("  Motherboard: " + getName() + " (" + manufacturer.getName()
                + ", сокет " + socket.getName() + ", чипсет " + chipset
                + ", PCIe " + pcieVersion.getVersion() + ", " + ramType.getName() + ")");
        System.out.println("       Совместимость: " + getCompatibilityInfo());
    }
}
