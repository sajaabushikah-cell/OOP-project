package computersystemproject2;

/**
 * Represents the complete computer system.
 * A Computer HAS-A CPU, a RAM and a Storage device (composition),
 * and coordinates the interaction between them.
 */
import java.util.ArrayList;
public class Computer {

    // Attributes (encapsulated)
    private String computerName;
    private CPU cpu;          // Has-a CPU
    private RAM ram;          // Has-a RAM
    private Storage storage;  // Has-a Storage
    private boolean powerOn;
    private ArrayList<Connectable> devices;

    // Constructor
    public Computer(String computerName, CPU cpu, RAM ram, Storage storage) {
        if (computerName == null || computerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Computer name cannot be empty.");
        }
        if (cpu == null || ram == null || storage == null) {
            throw new IllegalArgumentException("A computer must have a CPU, RAM and Storage.");
        }

        this.computerName = computerName.trim();
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;
        this.powerOn = false;
        this.devices = new ArrayList<>();
    }

    // ---------- Power control ----------

    // Power on (returns false if the computer is already on)
    public boolean powerOn() {
        if (powerOn) {
            return false;
        }
        powerOn = true;
        cpu.resetRegisters();     // CPU starts with clean registers
        return true;
    }

    // Shut down (returns false if the computer is already off)
    public boolean shutDown() {
        if (!powerOn) {
            return false;
        }
        powerOn = false;
        cpu.resetRegisters();     // CPU registers are cleared
        ram.clearMemory();        // RAM is volatile -> its content is lost
        return true;
    }

    // Display power status
    public void displayPowerStatus() {
        System.out.println("Power Status    : " + (powerOn ? "ON" : "OFF"));
    }

    // ---------- Operations that need the computer to be ON ----------
    // The Computer checks its own state, then delegates to its components.

    public boolean allocateMemory(double amount) {
        return powerOn && ram.allocateMemory(amount);
    }

    public boolean releaseMemory(double amount) {
        return powerOn && ram.releaseMemory(amount);
    }

    public boolean storeData(double amount) {
        return powerOn && storage.storeData(amount);
    }

    public boolean removeData(double amount) {
        return powerOn && storage.removeData(amount);
    }
    
    public boolean readStorageData(){
        if (!powerOn) {
        return false;
    }
    storage.readData();
        return true;
    }

    public boolean writeStorageData() {
       if (!powerOn) {
        return false;
    }
    storage.writeData();
       return true;
    }
    
    
    public void addDevice(Connectable device) {
    if (device == null) {
        System.out.println("Invalid device.");
        return;
    }

    if (devices.contains(device)) {
        System.out.println("Device is already added.");
        return;
    }

    devices.add(device);
    device.connect();
    }

    public void removeDevice(int index) {
        if (index < 0 || index >= devices.size()) {
           System.out.println("Invalid device number.");
        return;
    }

    Connectable device = devices.remove(index);
    device.disconnect();
    }

    public void displayDevices() {
        System.out.println("\n===== CONNECTED DEVICES =====");

        if (devices.isEmpty()) {
           System.out.println("No devices connected.");
        return;
    }

        for (int i = 0; i < devices.size(); i++) {
            System.out.println("\nDevice " + (i + 1) + ":");
            devices.get(i).displayDeviceInfo();
        }
    }
    
    // ---------- Hardware Upgrades ----------
    public boolean replaceCPU(CPU newCPU) {
        if (powerOn) {
            System.out.println("Error: Turn off the computer first.");
            return false;
        }

        if (newCPU == null) {
            System.out.println("Error: Invalid CPU.");
            return false;
        }

        cpu = newCPU;
        System.out.println("CPU replaced successfully.");
        return true;
    }

    public boolean replaceRAM(RAM newRAM) {
        if (powerOn) {
            System.out.println("Error: Turn off the computer first.");
            return false;
        }

        if (newRAM == null) {
            System.out.println("Error: Invalid RAM.");
            return false;
        }

        ram = newRAM;
        System.out.println("RAM replaced successfully.");
        return true;
    }

    public boolean replaceStorage(Storage newStorage) {
        if (powerOn) {
            System.out.println("Error: Turn off the computer first.");
            return false;
        }

        if (newStorage == null) {
            System.out.println("Error: Invalid Storage.");
            return false;
        }

        storage = newStorage;
        System.out.println("Storage replaced successfully.");
        return true;
    }


    // ---------- Display ----------

    public void displaySpecifications() {
        System.out.println("===== Computer Specifications =====");
        System.out.println("Computer Name   : " + computerName);

        System.out.println("\n--- CPU ---");
        cpu.displaySpecifications();

        System.out.println("\n--- RAM ---");
        ram.displayMemory();

        System.out.println("\n--- Storage ---");
        storage.displaySpecifications();

        System.out.println();
        displayPowerStatus();
    }

    // ---------- Getters (access hardware information) ----------

    public CPU getCPU() {
        return cpu;
    }

    public RAM getRAM() {
        return ram;
    }

    public Storage getStorage() {
        return storage;
    }

    public String getComputerName() {
        return computerName;
    }

    public boolean isPowerOn() {
        return powerOn;
    }
}
