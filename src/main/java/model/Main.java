package model;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static List<HardwareComponent> components = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    private static ApplicationContext context;

    public static void main(String[] args) {
        context = new AnnotationConfigApplicationContext(AppConfig.class);

        ComponentFactory high = context.getBean("highEndFactory", ComponentFactory.class);
        ComponentFactory budget = context.getBean("budgetFactory", ComponentFactory.class);

        components.add(high.createCPU());
        components.add(high.createGPU());
        components.add(high.createMotherboard());
        components.add(high.createRAM());
        components.add(budget.createCPU());
        components.add(budget.createGPU());
        components.add(budget.createMotherboard());
        components.add(budget.createRAM());

        System.out.println("=== Система сборки компьютеров ===");

        boolean run = true;
        while (run) {
            System.out.println("\nКоманды:");
            System.out.println("  1 - Показать все компоненты");
            System.out.println("  2 - Добавить компонент");
            System.out.println("  3 - Сгенерировать конфигурации");
            System.out.println("  0 - Выход");
            System.out.print("Ваш выбор: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    showComponents();
                    break;
                case "2":
                    addComponent();
                    break;
                case "3":
                    generateConfigurations();
                    break;
                case "0":
                    run = false;
                    System.out.println("До свидания.");
                    break;
                default:
                    System.out.println("Неверная команда.");
            }
        }

        scanner.close();
        ((AnnotationConfigApplicationContext) context).close();
    }

    private static void showComponents() {
        if (components.isEmpty()) {
            System.out.println("Нет компонентов.");
            return;
        }
        System.out.println("\n=== Все компоненты ===");
        for (HardwareComponent c : components) {
            System.out.print(c.getId() + " | " + c.getType().getRusName() + " | "
                    + c.getName() + " | " + c.getManufacturer().getName());

            if (c instanceof CPU) {
                System.out.println(" | Сокет: " + ((CPU) c).getSocket().getName());
            } else if (c instanceof GPU) {
                System.out.println(" | PCIe: " + ((GPU) c).getPcieVersion().getVersion());
            } else if (c instanceof Motherboard) {
                Motherboard mb = (Motherboard) c;
                System.out.println(" | Сокет: " + mb.getSocket().getName()
                        + ", PCIe: " + mb.getPcieVersion().getVersion()
                        + ", RAM: " + mb.getRamType().getName());
            } else if (c instanceof RAM) {
                System.out.println(" | " + ((RAM) c).getCapacity() + "GB " + ((RAM) c).getRamType().getName());
            }

            System.out.println("   Совместимость: " + c.getCompatibilityInfo());
        }
    }

    private static void addComponent() {
        System.out.println("\n=== Добавление компонента ===");
        System.out.print("Тип (CPU/GPU/Motherboard/RAM): ");
        String typeStr = scanner.nextLine().trim().toLowerCase();

        ComponentType ct = null;
        if (typeStr.contains("cpu")) {
            ct = ComponentType.CPU;
        } else if (typeStr.contains("gpu")) {
            ct = ComponentType.GPU;
        } else if (typeStr.contains("motherboard")) {
            ct = ComponentType.MOTHERBOARD;
        } else if (typeStr.contains("ram")) {
            ct = ComponentType.RAM;
        } else {
            System.out.println("Неизвестный тип.");
            return;
        }

        System.out.print("ID: ");
        String id = scanner.nextLine().trim();
        if (id.isEmpty()) {
            System.out.println("ID не может быть пустым.");
            return;
        }

        System.out.print("Наименование: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Наименование не может быть пустым.");
            return;
        }

        System.out.print("Производитель (Intel, AMD, NVIDIA, Gigabyte, MSI, Corsair, Kingston): ");
        String manufStr = scanner.nextLine().trim();
        Manufacturer manuf = Manufacturer.fromString(manufStr);
        if (manuf == null) {
            System.out.println("Неизвестный производитель.");
            return;
        }

        try {
            switch (ct) {
                case CPU:
                    System.out.print("Количество ядер: ");
                    int cores = Integer.parseInt(scanner.nextLine().trim());
                    System.out.print("Частота (ГГц): ");
                    double freq = Double.parseDouble(scanner.nextLine().trim());
                    System.out.print("Сокет (LGA1700, AM4, AM5): ");
                    String sockStr = scanner.nextLine().trim();
                    SocketType sock = SocketType.fromString(sockStr);
                    if (sock == null) {
                        System.out.println("Неверный сокет.");
                        return;
                    }
                    components.add(new CPU(id, name, manuf, cores, freq, sock));
                    break;

                case GPU:
                    System.out.print("Объём видеопамяти (GB): ");
                    int mem = Integer.parseInt(scanner.nextLine().trim());
                    System.out.print("Версия PCIe (3.0, 4.0, 5.0): ");
                    String pcieStr = scanner.nextLine().trim();
                    PCIeVersion pcie = PCIeVersion.fromString(pcieStr);
                    components.add(new GPU(id, name, manuf, mem, pcie));
                    break;

                case MOTHERBOARD:
                    System.out.print("Сокет (LGA1700, AM4, AM5): ");
                    String mbSockStr = scanner.nextLine().trim();
                    SocketType mbSock = SocketType.fromString(mbSockStr);
                    if (mbSock == null) {
                        System.out.println("Неверный сокет.");
                        return;
                    }
                    System.out.print("Чипсет: ");
                    String chipset = scanner.nextLine().trim();
                    System.out.print("Версия PCIe (3.0, 4.0, 5.0): ");
                    PCIeVersion mbPcie = PCIeVersion.fromString(scanner.nextLine().trim());
                    System.out.print("Тип RAM (DDR4, DDR5): ");
                    RAMType ramType = RAMType.fromString(scanner.nextLine().trim());
                    if (ramType == null) ramType = RAMType.DDR4;
                    components.add(new Motherboard(id, name, manuf, mbSock, chipset, mbPcie, ramType));
                    break;

                case RAM:
                    System.out.print("Объём (GB): ");
                    int cap = Integer.parseInt(scanner.nextLine().trim());
                    System.out.print("Тип (DDR4, DDR5): ");
                    RAMType rt = RAMType.fromString(scanner.nextLine().trim());
                    if (rt == null) rt = RAMType.DDR4;
                    components.add(new RAM(id, name, manuf, cap, rt));
                    break;
            }
            System.out.println("Компонент добавлен.");
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: введено некорректное число.");
        }
    }

    private static void generateConfigurations() {
        boolean hasCPU = false;
        boolean hasMotherboard = false;
        boolean hasRAM = false;

        for (HardwareComponent c : components) {
            if (c instanceof CPU) hasCPU = true;
            if (c instanceof Motherboard) hasMotherboard = true;
            if (c instanceof RAM) hasRAM = true;
        }

        if (!hasCPU || !hasMotherboard || !hasRAM) {
            System.out.println("Не хватает компонентов: нужны CPU, материнская плата и RAM.");
            return;
        }

        ComputerAssembler assembler = context.getBean(ComputerAssembler.class);
        List<HardwareComponent> componentsCopy = new ArrayList<>(components);
        List<Computer> configs = assembler.assembleAllConfigurations(componentsCopy);

        if (configs.isEmpty()) {
            System.out.println("Нет совместимых конфигураций.");
            return;
        }

        System.out.println("\n=== Найдено конфигураций: " + configs.size() + " ===");
        int cnt = 1;
        for (Computer comp : configs) {
            System.out.println("\nКонфигурация #" + cnt);
            comp.displayConfiguration();
            cnt++;
        }
    }
}
