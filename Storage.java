package computersystemproject2;

/**
 * Represents a storage device (e.g. SSD or HDD).
 * Keeps track of total and used capacity and simulates storing/removing data.
 */
public abstract class Storage {
    
    // Attributes (encapsulated)
    private String deviceName;
    private double totalCapacity;   // in GB
    private double usedCapacity;    // in GB

    // Constructor
    public Storage(String deviceName, double totalCapacity) {

        if (deviceName == null || deviceName.trim().isEmpty()) {
            throw new IllegalArgumentException("Storage device name cannot be empty.");
        }
        if (totalCapacity <= 0) {
            throw new IllegalArgumentException("Storage capacity must be positive.");
        }

        this.deviceName = deviceName.trim();
        this.totalCapacity = totalCapacity;
        this.usedCapacity = 0;
    }
    
    //Abstract methods
    public abstract void readData();
    public abstract void writeData();
    
    // Report available storage space
    public double getAvailableCapacity() {
        return totalCapacity - usedCapacity;
    }

    // Simulate storing data (returns false if the operation is invalid)
    public boolean storeData(double amount) {
        if (amount <= 0 || amount > getAvailableCapacity()) {
            return false;
        }
        usedCapacity += amount;
        return true;
    }

    // Simulate removing data (returns false if the operation is invalid)
    public boolean removeData(double amount) {
        if (amount <= 0 || amount > usedCapacity) {
            return false;
        }
        usedCapacity -= amount;
        return true;
    }

    // Display storage specifications
    public void displaySpecifications() {
        System.out.println("Storage Device  : " + deviceName);
        System.out.println("Total Capacity  : " + totalCapacity + " GB");
        System.out.println("Used Capacity   : " + usedCapacity + " GB");
        System.out.println("Available Space : " + getAvailableCapacity() + " GB");
    }

    // ---------- Getters ----------

    public String getDeviceName() {
        return deviceName;
    }

    public double getTotalCapacity() {
        return totalCapacity;
    }

    public double getUsedCapacity() {
        return usedCapacity;
    }
}
