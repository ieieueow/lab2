package model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class ConfigurationGenerator implements Iterable<Computer> {
    private List<CPU> cpus;
    private List<GPU> gpus;
    private List<Motherboard> motherboards;
    private List<RAM> rams;

    public ConfigurationGenerator(List<HardwareComponent> components) {
        cpus = new ArrayList<>();
        gpus = new ArrayList<>();
        motherboards = new ArrayList<>();
        rams = new ArrayList<>();

        for (HardwareComponent c : components) {
            if (c instanceof CPU) {
                cpus.add((CPU) c);
            } else if (c instanceof GPU) {
                gpus.add((GPU) c);
            } else if (c instanceof Motherboard) {
                motherboards.add((Motherboard) c);
            } else if (c instanceof RAM) {
                rams.add((RAM) c);
            }
        }
    }

    @Override
    public Iterator<Computer> iterator() {
        return new ConfigIterator();
    }

    private class ConfigIterator implements Iterator<Computer> {
        private int cpuIdx = 0;
        private int gpuIdx = 0;
        private int mbIdx = 0;
        private int ramIdx = 0;
        private int totalCombinations;
        private int currentCombination = 0;

        ConfigIterator() {
            totalCombinations = cpus.size() * motherboards.size() * rams.size();
            if (!gpus.isEmpty()) {
                totalCombinations *= gpus.size();
            }
        }

        @Override
        public boolean hasNext() {
            return currentCombination < totalCombinations;
        }

        @Override
        public Computer next() {
            if (!hasNext()) throw new NoSuchElementException();

            CPU cpu = cpus.get(cpuIdx);
            GPU gpu = gpus.isEmpty() ? null : gpus.get(gpuIdx);
            Motherboard mb = motherboards.get(mbIdx);
            RAM ram = rams.get(ramIdx);

            // инкрементируем индексы
            ramIdx++;
            if (ramIdx >= rams.size()) {
                ramIdx = 0;
                if (!gpus.isEmpty()) {
                    gpuIdx++;
                    if (gpuIdx >= gpus.size()) {
                        gpuIdx = 0;
                        cpuIdx++;
                    }
                } else {
                    cpuIdx++;
                }

                if (cpuIdx >= cpus.size()) {
                    cpuIdx = 0;
                    mbIdx++;
                    if (mbIdx >= motherboards.size()) {
                        mbIdx = 0;
                    }
                }
            }

            currentCombination++;

            try {
                Computer.Builder builder = new Computer.Builder()
                        .setCpu(cpu)
                        .setMotherboard(mb)
                        .setRam(ram);
                if (gpu != null) {
                    builder.setGpu(gpu);
                }
                return builder.build();
            } catch (IllegalStateException e) {
                if (hasNext()) {
                    return next();
                } else {
                    throw new NoSuchElementException();
                }
            }
        }
    }
}
