package model;

public class CPU extends HardwareComponent {
    private int cores;
    private double frequency;
    private SocketType socket;

    public CPU(String id, String name, Manufacturer manufacturer, int cores, double frequency, SocketType socket) {
        super(id, name, manufacturer);
        this.cores = cores;
        this.frequency = frequency;
        this.socket = socket;
    }

    @Override
    public ComponentType getType() { return ComponentType.CPU; }

    @Override
    public String getCompatibilityKey() { return socket.getName(); }

    public SocketType getSocket() { return socket; }
    public int getCores() { return cores; }
    public double getFrequency() { return frequency; }

    @Override
    public String getCompatibilityInfo() {
        return "Сокет: " + socket.getName() + ", производитель: " + getManufacturer().getName();
    }

    @Override
    public void displayInfo() {
        System.out.println("  CPU: " + getName() + " (" + manufacturer.getName() + ", "
                + cores + " ядер, " + frequency + " ГГц, сокет " + socket.getName() + ")");
        System.out.println("       Совместимость: " + getCompatibilityInfo());
    }
}
