package computersystemproject2;

/**
 * Represents the Central Processing Unit (CPU) of the computer.
 * Holds the CPU specifications and its internal registers.
 * (Instruction execution will be added in Phase 3.)
 */
public class CPU {

    // Attributes (encapsulated)
    private String model;
    private int cores;
    private double clockSpeed;     // in GHz
    private int accumulator;       // Accumulator register
    private int programCounter;    // Program counter register

    // Constructor
    public CPU(String model, int cores, double clockSpeed) {

        if (model == null || model.trim().isEmpty()) {
            throw new IllegalArgumentException("CPU model cannot be empty.");
        }
        if (cores <= 0) {
            throw new IllegalArgumentException("Number of cores must be positive.");
        }
        if (clockSpeed <= 0) {
            throw new IllegalArgumentException("Clock speed must be positive.");
        }

        this.model = model.trim();
        this.cores = cores;
        this.clockSpeed = clockSpeed;
        this.accumulator = 0;
        this.programCounter = 0;
    }

    // Display CPU specifications
    public void displaySpecifications() {
        System.out.println("CPU Model       : " + model);
        System.out.println("Number of Cores : " + cores);
        System.out.println("Clock Speed     : " + clockSpeed + " GHz");
    }

    // Display CPU registers (current state)
    public void displayRegisters() {
        System.out.println("Accumulator     : " + accumulator);
        System.out.println("Program Counter : " + programCounter);
    }

    // Reset CPU registers
    public void resetRegisters() {
        accumulator = 0;
        programCounter = 0;
    }

    // ---------- Controlled access to CPU state ----------

    public void setAccumulator(int value) {
        accumulator = value;
    }

    // The program counter can never be negative
    public boolean setProgramCounter(int value) {
        if (value < 0) {
            return false;
        }
        programCounter = value;
        return true;
    }

    public void incrementProgramCounter() {
        programCounter++;
    }

    // ---------- Getters ----------

    public String getModel() {
        return model;
    }

    public int getCores() {
        return cores;
    }

    public double getClockSpeed() {
        return clockSpeed;
    }

    public int getAccumulator() {
        return accumulator;
    }

    public int getProgramCounter() {
        return programCounter;
    }
}
