/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package computersystemproject2;

/**
 *
 * @author TTC
 */
public class Printer implements Connectable{
    
    // Attributes (encapsulated)
    private String deviceName;
    private boolean connected;

    public Printer(String deviceName) {
        if (deviceName == null || deviceName.trim().isEmpty()){
            throw new IllegalArgumentException("Invalid printer name.");
        }
        this.deviceName = deviceName;
        this.connected = false;
    }
    
    @Override
    public void connect() {
        if(!connected){
            connected = true;
            System.out.println(deviceName + " connected successfully.");
        } 
        else{
            System.out.println(deviceName + " is already connected.");
        }
    }

    @Override
    public void disconnect() {
        if(connected){
           connected = false;
           System.out.println(deviceName + " disconnected successfully.");
        } 
        else{
           System.out.println(deviceName + " is already disconnected.");
        }
    }

    @Override
    public void displayDeviceInfo() {
        System.out.println("Device Type : Printer");
        System.out.println("Device Name : " + deviceName);
        System.out.println("Status      : " + (connected ? "Connected" : "Disconnected"));
    }
    
}
