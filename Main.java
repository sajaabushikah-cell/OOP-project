package computersystemproject2;
import java.util.Scanner;
/**
 * Console application for interacting with the computer system (Phase 1).
 */
public class Main {
    private static final Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        
        System.out.println("===== MiniComputer Simulator - Phase 1 =====");
        Computer computer = createComputer();
        int choice;

        do {
            printMenu();
            choice = readInt("Enter your choice: ");

            switch(choice){
                case 1:
                    if(computer.powerOn()){
                        System.out.println("Computer is ON.");
                    } 
                    else{
                        System.out.println("Computer is already ON.");
                    }
                    break;
                case 2:
                    if(computer.shutDown()){
                        System.out.println("Computer is OFF. (RAM cleared, CPU registers reset)");
                    }
                    else{
                        System.out.println("Computer is already OFF.");
                    }
                    break;
                case 3:
                    computer.displayPowerStatus();
                    break;
                case 4:
                    computer.displaySpecifications();
                    break;
                case 5:
                    System.out.println("--- CPU ---");
                    computer.getCPU().displaySpecifications();
                    computer.getCPU().displayRegisters();
                    break;
                case 6:
                    computer.getCPU().resetRegisters();
                    System.out.println("CPU registers have been reset.");
                    break;
                case 7:
                    System.out.println("--- RAM ---");
                    computer.getRAM().displayMemory();
                    break;
                case 8: {
                    double amount = readDouble("Enter RAM amount to allocate (GB): ");
                    if (!computer.isPowerOn()){
                        System.out.println("Error: Turn the computer ON first.");
                    } 
                    else if(computer.allocateMemory(amount)){
                        System.out.println("RAM allocated successfully!");
                    }
                    else {
                        System.out.println("Invalid RAM allocation! Amount must be positive and <= " + computer.getRAM().getAvailableMemory() + " GB.");
                    }
                    break;
                }
                case 9: {
                    double amount = readDouble("Enter RAM amount to release (GB): ");
                    if(!computer.isPowerOn()){
                        System.out.println("Error: Turn the computer ON first.");
                    } 
                    else if(computer.releaseMemory(amount)){
                        System.out.println("RAM released successfully!");
                    } 
                    else{
                        System.out.println("Invalid RAM release! Amount must be positive and <= " + computer.getRAM().getUsedMemory() + " GB.");
                    }
                    break;
                }
                case 10:
                    System.out.println("--- Storage ---");
                    computer.getStorage().displaySpecifications();
                    break;
                case 11: {
                    double amount = readDouble("Enter data size to store (GB): ");
                    if (!computer.isPowerOn()){
                        System.out.println("Error: Turn the computer ON first.");
                    } 
                    else if(computer.storeData(amount)){
                        System.out.println("Data stored successfully!");
                    } 
                    else{
                        System.out.println("Invalid operation! Size must be positive and <= " + computer.getStorage().getAvailableCapacity() + " GB.");
                    }
                    break;
                }
                case 12: {
                    double amount = readDouble("Enter data size to remove (GB): ");
                    if(!computer.isPowerOn()){
                        System.out.println("Error: Turn the computer ON first.");
                    }
                    else if(computer.removeData(amount)){
                        System.out.println("Data removed successfully!");
                    } 
                    else{
                        System.out.println("Invalid removal! Size must be positive and <= " + computer.getStorage().getUsedCapacity() + " GB.");
                    }
                    break;
                }
                case 13:
                    if(computer.readStorageData()){
                        // The storage device performs its own read operation
                    } 
                    else{
                      System.out.println("Error: Turn the computer ON first.");
                    }
                break;
                case 14:
                    if (computer.writeStorageData()) {
                       // The storage device performs its own write operation
                    } 
                    else {
                       System.out.println("Error: Turn the computer ON first.");
                    }
                break;
                case 15: {
                       System.out.println("1. Add Printer");
                       System.out.println("2. Add Keyboard");
                       int deviceChoice = readInt("Choose device type: ");

                    try {
                        if (deviceChoice == 1) {
                           String name = readLine("Enter printer name: ");
                           computer.addDevice(new Printer(name));
                        } 
                        else if (deviceChoice == 2) {
                            String name = readLine("Enter keyboard name: ");
                            String connection = readLine("Enter connection type (USB/Wireless): ");
                            computer.addDevice(new Keyboard(name, connection));
                        } 
                        else {
                            System.out.println("Invalid device type.");
                        }
                    } 
                    catch (IllegalArgumentException e) {
                         System.out.println("Error: " + e.getMessage());
                    }
                break;
                }

                case 16:
                    computer.displayDevices();
                break;
                case 17:
                    computer.displayDevices();
                    int deviceNumber = readInt("Enter device number to disconnect: ");
                    computer.removeDevice(deviceNumber - 1);
                break;
                case 18: {
                    String model = readLine("Enter new CPU model: ");
                    int cores = readInt("Enter number of cores: ");
                    double clock = readDouble("Enter clock speed (GHz): ");

                    CPU newCPU = new CPU(model, cores, clock);
                    computer.replaceCPU(newCPU);
                break;
                }

                case 19: {
                    double capacity = readDouble("Enter new RAM capacity (GB): ");

                    RAM newRAM = new RAM(capacity);
                    computer.replaceRAM(newRAM);
                break;
                }

                case 20: {
                    System.out.println("Choose new Storage Type:");
                    System.out.println("1. HDD");
                    System.out.println("2. SSD");
                    System.out.println("3. Flash");
                    System.out.println("4. CD");

                    int type = readInt("Enter storage type: ");
                    String name = readLine("Enter storage name: ");
                    double capacity = readDouble("Enter storage capacity (GB): ");
                    Storage newStorage;
                    newStorage = null;
                    
                    switch (type) {
                        case 1:
                            newStorage = new HDD(name, capacity);
                        break;
                        case 2:
                            newStorage = new SSD(name, capacity);
                         break;
                        case 3: {
                            String usbVersion = readLine("USB Version: ");
                            double readSpeed = readDouble("Read speed (MB/s): ");
                            double writeSpeed = readDouble("Write speed (MB/s): ");
                            newStorage = new Flash(name, capacity, usbVersion, readSpeed, writeSpeed);
                        break;
                        }
                        case 4: {
                            String discType = readLine("Disc Type (CD-ROM/CD-R/CD-RW): ");
                            double readSpeed = readDouble("Read speed (MB/s): ");
                            double writeSpeed = readDouble("Write speed (MB/s): ");
                            int writableChoice = readInt("Writable? (1 = Yes, 0 = No): ");
                            if (writableChoice != 0 && writableChoice != 1) {
                               System.out.println("Invalid writable option.");
                               break;
                            }
                            newStorage = new CD(name, capacity, discType,
                            readSpeed, writeSpeed, writableChoice == 1);
                        break;
                        }
                        default:
                        System.out.println("Invalid storage type.");
                        break;
                    }
                    if (type >= 1 && type <= 4) {
                       if (newStorage != null) {
                           computer.replaceStorage(newStorage);
                       }
                    }
                    break;
                }
                case 0:
                    System.out.println("Exiting Computer System...");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } 
        while (choice != 0);
        input.close();
    }

    // ---------- Computer creation ----------
    // Lets the user build a computer with a specified CPU, RAM and Storage,
    // or use a default configuration.

    private static Computer createComputer() {

        System.out.println("1. Use default computer configuration");
        System.out.println("2. Create a custom computer");
        int option = readInt("Choose an option: ");

        if(option != 2){
        Computer computer = new Computer("My Computer", new CPU("Intel Core i5", 4, 3.2), new RAM(16), new SSD("SSD", 512));
        System.out.println("Default computer created.");
        return computer;
        }

        while(true){
            try{
                String name = readLine("Computer name: ");
                String cpuModel = readLine("CPU model: ");
                int cores = readInt("Number of cores: ");
                double clock = readDouble("Clock speed (GHz): ");
                CPU cpu = new CPU(cpuModel, cores, clock);
                double ramSize = readDouble("RAM capacity (GB): ");
                RAM ram = new RAM(ramSize);

                System.out.println("\nChoose Storage Type:");
                System.out.println("1. HDD");
                System.out.println("2. SSD");
                System.out.println("3. Flash");
                System.out.println("4. CD");

                int storageChoice = readInt("Enter storage type: ");
                String deviceName = readLine("Storage device name: ");
                double storageSize = readDouble("Storage capacity (GB): ");
                 Storage storage;

            switch(storageChoice){
                case 1:
                        storage = new HDD(deviceName, storageSize);
                    break;
                case 2:
                        storage = new SSD(deviceName, storageSize);
                    break;
                case 3: {
                    String usbVersion = readLine("USB Version: ");
                    double readSpeed = readDouble("Read speed (MB/s): ");
                    double writeSpeed = readDouble("Write speed (MB/s): ");

                    storage = new Flash(deviceName, storageSize,
                            usbVersion, readSpeed, writeSpeed);
                    break;
                }

                case 4: {
                    String discType = readLine("Disc Type (CD-ROM/CD-R/CD-RW): ");
                    double readSpeed = readDouble("Read speed (MB/s): ");
                    double writeSpeed = readDouble("Write speed (MB/s): ");
                    int writableChoice = readInt("Writable? (1 = Yes, 0 = No): ");

                    if (writableChoice != 0 && writableChoice != 1) {
                        throw new IllegalArgumentException("Enter 1 or 0 for writable option.");
                    }
                    boolean writable = (writableChoice == 1);
                    storage = new CD(deviceName, storageSize, discType, readSpeed, writeSpeed, writable);
                    break;
                }
                default:
                    throw new IllegalArgumentException("Invalid storage type!");
            }

            Computer computer = new Computer(name, cpu, ram, storage);
            System.out.println("Computer \"" + computer.getComputerName() + "\" created successfully!");
            return computer;

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            System.out.println("Please try again.\n");
        }
    }
}

    private static void printMenu(){
        System.out.println("\n===== COMPUTER SYSTEM MENU =====");
        System.out.println(" 1. Power On");
        System.out.println(" 2. Shut Down");
        System.out.println(" 3. Display Power Status");
        System.out.println(" 4. Display Computer Specifications");
        System.out.println(" 5. Display CPU Information");
        System.out.println(" 6. Reset CPU Registers");
        System.out.println(" 7. Display RAM Information");
        System.out.println(" 8. Allocate RAM");
        System.out.println(" 9. Release RAM");
        System.out.println("10. Display Storage Information");
        System.out.println("11. Store Data");
        System.out.println("12. Remove Data");
        System.out.println("13. Read Data from Storage");
        System.out.println("14. Write Data to Storage");
        System.out.println("15. Add Peripheral Device");
        System.out.println("16. Display Connected Devices");
        System.out.println("17. Disconnect Peripheral Device");
        System.out.println("18. Upgrade CPU");
        System.out.println("19. Upgrade RAM");
        System.out.println("20. Upgrade Storage");
        System.out.println(" 0. Exit");
    }

    // ---------- Safe input helpers (program never crashes on bad input) ----------

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return input.nextLine();
    }

    private static int readInt(String prompt) {
        while (true) {
            String line = readLine(prompt).trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true){
            String line = readLine(prompt).trim();
            try{
                return Double.parseDouble(line);
            } 
            catch (NumberFormatException e){
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
