/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package computersystemproject2;

/**
 *
 * @author TTC
 */
public class SSD extends Storage {

    // Constructor
    public SSD(String deviceName, double totalCapacity) {
        super(deviceName, totalCapacity);
    }
    
    // Override Methodes
    @Override
    public void readData() {
        System.out.println("Reading data from SSD...");
        System.out.println("SSD access speed: 500 MB/s");
    }

    @Override
    public void writeData() {
        System.out.println("Writing data to SSD...");
        System.out.println("SSD write speed: 450 MB/s");
    }
}
