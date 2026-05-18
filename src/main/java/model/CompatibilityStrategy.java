package model;

public class CompatibilityStrategy {

    public static class SocketCompatibility implements CompatibilityChecker {
        @Override
        public boolean areCompatible(HardwareComponent c1, HardwareComponent c2) {
            if (c1 instanceof CPU && c2 instanceof Motherboard) {
                return ((CPU) c1).getSocket().equals(((Motherboard) c2).getSocket());
            }
            if (c1 instanceof Motherboard && c2 instanceof CPU) {
                return ((Motherboard) c1).getSocket().equals(((CPU) c2).getSocket());
            }
            return true;
        }
    }

    public static class RAMCompatibility implements CompatibilityChecker {
        @Override
        public boolean areCompatible(HardwareComponent c1, HardwareComponent c2) {
            if (c1 instanceof RAM && c2 instanceof Motherboard) {
                return ((RAM) c1).getRamType() == ((Motherboard) c2).getRamType();
            }
            if (c1 instanceof Motherboard && c2 instanceof RAM) {
                return ((Motherboard) c1).getRamType() == ((RAM) c2).getRamType();
            }
            return true;
        }
    }

    public static class PCIeCompatibility implements CompatibilityChecker {
        @Override
        public boolean areCompatible(HardwareComponent c1, HardwareComponent c2) {
            if (c1 instanceof GPU && c2 instanceof Motherboard) {
                return checkPCIe(((GPU) c1).getPcieVersion(), ((Motherboard) c2).getPcieVersion());
            }
            if (c1 instanceof Motherboard && c2 instanceof GPU) {
                return checkPCIe(((GPU) c2).getPcieVersion(), ((Motherboard) c1).getPcieVersion());
            }
            return true;
        }

        private boolean checkPCIe(PCIeVersion gpuPcie, PCIeVersion mbPcie) {
            int gpuVer = Integer.parseInt(gpuPcie.getVersion().replace(".", ""));
            int mbVer = Integer.parseInt(mbPcie.getVersion().replace(".", ""));
            return gpuVer <= mbVer;
        }
    }
}
