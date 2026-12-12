/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package computersystemproject2;

/**
 *
 * @author TTC
 */
public class CD extends Storage{
    
    // Attributes (encapsulated)
    private String discType; 
    private double readSpeed;
    private double writeSpeed;
    private boolean writable; // Is it allowed to writr or not

    // Constructor 
    public CD(String deviceName, double totalCapacity,
              String discType, double readSpeed,
              double writeSpeed, boolean writable) {

        super(deviceName, totalCapacity);

        if (discType == null || discType.trim().isEmpty()
                || readSpeed <= 0 || writeSpeed <= 0) {
            throw new IllegalArgumentException("Invalid CD specifications.");
        }

        this.discType = discType;
        this.readSpeed = readSpeed;
        this.writeSpeed = writeSpeed;
        this.writable = writable;
    }

    @Override
    public void readData() {
        System.out.println("Reading data from CD...");
        System.out.println("CD read speed: " + readSpeed + " MB/s");
    }

    @Override
    public void writeData() {
        if (!writable) {
            System.out.println("Error: This CD is read-only.");
            return;
        }

        System.out.println("Writing data to CD...");
        System.out.println("CD write speed: " + writeSpeed + " MB/s");
    }

    @Override
    public void displaySpecifications() {
        super.displaySpecifications();
        System.out.println("Disc Type       : " + discType);
        System.out.println("Read Speed      : " + readSpeed + " MB/s");
        System.out.println("Write Speed     : " + writeSpeed + " MB/s");
        System.out.println("Writable        : " + writable);
    }
}

