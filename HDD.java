/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package computersystemproject2;

/**
 *
 * @author TTC
 */
public class HDD extends Storage{

    // Constructor
    public HDD(String deviceName, double totalCapacity) {
        super(deviceName, totalCapacity);
    }

    //Override Methodes
    @Override
    public void readData() {
        System.out.println("Reading data from HDD...");
        System.out.println("HDD access speed: 100 MB/s");
    }

    @Override
    public void writeData() {
        System.out.println("Writing data to HDD...");
        System.out.println("HDD write speed: 80 MB/s");
    }
    
}
