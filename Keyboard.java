/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package computersystemproject2;

/**
 *
 * @author TTC
 */
public class Keyboard implements Connectable{
    
    private String deviceName;
    private String connectionType;
    private boolean connected;

    public Keyboard(String deviceName, String connectionType){
        if (deviceName == null || deviceName.trim().isEmpty() || connectionType == null || connectionType.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid keyboard specifications.");
        }
        this.deviceName = deviceName;
        this.connectionType = connectionType;
    }

    @Override
    public void connect() {
        if (!connected) {
            connected = true;
            System.out.println(deviceName + " connected successfully.");
        } 
        else{
            System.out.println(deviceName + " is already connected.");
        }
    }

    @Override
    public void disconnect() {
        if (connected){
            connected = false;
            System.out.println(deviceName + " disconnected successfully.");
        } 
        else{
            System.out.println(deviceName + " is already disconnected.");
        }
    }

    @Override
    public void displayDeviceInfo() {
        System.out.println("Device Type: Keyboard");
        System.out.println("Device Name: " + deviceName);
        System.out.println("Connection Type: " + connectionType);
        System.out.println("Status: " + (connected ? "Connected" : "Disconnected"));
    }
}
