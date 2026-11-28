package computersystemproject2;

/**
 * Represents the complete computer system.
 * A Computer HAS-A CPU, a RAM and a Storage device (composition),
 * and coordinates the interaction between them.
 */
public class Computer {

    // Attributes (encapsulated)
    private String computerName;
    private CPU cpu;          // Has-a CPU
    private RAM ram;          // Has-a RAM
    private Storage storage;  // Has-a Storage
    private boolean powerOn;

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
