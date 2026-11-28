package computersystemproject2;

/**
 * Represents the main memory (RAM) of the computer.
 * Keeps track of total and used memory and prevents invalid operations.
 */
public class RAM {

    // Attributes (encapsulated)
    private double totalCapacity;   // in GB
    private double usedMemory;      // in GB

    // Constructor
    public RAM(double totalCapacity) {

        if (totalCapacity <= 0) {
            throw new IllegalArgumentException("RAM capacity must be positive.");
        }

        this.totalCapacity = totalCapacity;
        this.usedMemory = 0;
    }

    // Calculate available memory
    public double getAvailableMemory() {
        return totalCapacity - usedMemory;
    }

    // Allocate memory (returns false if the operation is invalid)
    public boolean allocateMemory(double amount) {

        if (amount <= 0 || amount > getAvailableMemory()) {
            return false;
        }

        usedMemory += amount;
        return true;
    }

    // Release memory (returns false if the operation is invalid)
    public boolean releaseMemory(double amount) {

        if (amount <= 0 || amount > usedMemory) {
            return false;
        }

        usedMemory -= amount;
        return true;
    }

    // Free all memory (RAM is volatile: it is cleared when the computer shuts down)
    public void clearMemory() {
        usedMemory = 0;
    }

    // Display RAM information
    public void displayMemory() {
        System.out.println("Total RAM       : " + totalCapacity + " GB");
        System.out.println("Used RAM        : " + usedMemory + " GB");
        System.out.println("Available RAM   : " + getAvailableMemory() + " GB");
    }

    // ---------- Getters ----------

    public double getTotalCapacity() {
        return totalCapacity;
    }

    public double getUsedMemory() {
        return usedMemory;
    }
}
