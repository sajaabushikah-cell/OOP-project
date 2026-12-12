/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package computersystemproject2;

/**
 *
 * @author TTC
 */
public class Flash extends Storage{
    
    // Attributes (encapsulated)
    private String usbVersion;    // USB Version
    private double readSpeed;
    private double writeSpeed;

    // Constructor
    public Flash(String deviceName, double totalCapacity, String usbVersion, double readSpeed, double writeSpeed) {
        super(deviceName, totalCapacity);
        if (usbVersion == null || usbVersion.trim().isEmpty() || readSpeed <= 0 || writeSpeed <= 0){
            throw new IllegalArgumentException("Invalid Flash specifications.");
        }
        this.usbVersion = usbVersion;
        this.readSpeed = readSpeed;
        this.writeSpeed = writeSpeed;
    }
    
    // Override Methodes
    @Override
    public void readData() {
        System.out.println("Reading data from Flash...");
        System.out.println("Flash read speed: " + readSpeed + " MB/s");
    }

    @Override
    public void writeData() {
        System.out.println("Writing data to Flash...");
        System.out.println("Flash write speed: " + writeSpeed + " MB/s");
    }
    
    @Override
    public void displaySpecifications() {
        super.displaySpecifications(); 
        System.out.println("USB Version: " + usbVersion);
        System.out.println("Read Speed: " + readSpeed + " MB/s");
        System.out.println("Write Speed: " + writeSpeed + " MB/s");
    }
    
    
}
