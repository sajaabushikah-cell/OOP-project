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

            switch (choice) {

                case 1:
                    if (computer.powerOn()) {
                        System.out.println("Computer is ON.");
                    } else {
                        System.out.println("Computer is already ON.");
                    }
                    break;

                case 2:
                    if (computer.shutDown()) {
                        System.out.println("Computer is OFF. (RAM cleared, CPU registers reset)");
                    } else {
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
                    if (!computer.isPowerOn()) {
                        System.out.println("Error: Turn the computer ON first.");
                    } else if (computer.allocateMemory(amount)) {
                        System.out.println("RAM allocated successfully!");
                    } else {
                        System.out.println("Invalid RAM allocation! Amount must be positive and <= "
                                + computer.getRAM().getAvailableMemory() + " GB.");
                    }
                    break;
                }

                case 9: {
                    double amount = readDouble("Enter RAM amount to release (GB): ");
                    if (!computer.isPowerOn()) {
                        System.out.println("Error: Turn the computer ON first.");
                    } else if (computer.releaseMemory(amount)) {
                        System.out.println("RAM released successfully!");
                    } else {
                        System.out.println("Invalid RAM release! Amount must be positive and <= "
                                + computer.getRAM().getUsedMemory() + " GB.");
                    }
                    break;
                }

                case 10:
                    System.out.println("--- Storage ---");
                    computer.getStorage().displaySpecifications();
                    break;

                case 11: {
                    double amount = readDouble("Enter data size to store (GB): ");
                    if (!computer.isPowerOn()) {
                        System.out.println("Error: Turn the computer ON first.");
                    } else if (computer.storeData(amount)) {
                        System.out.println("Data stored successfully!");
                    } else {
                        System.out.println("Invalid operation! Size must be positive and <= "
                                + computer.getStorage().getAvailableCapacity() + " GB.");
                    }
                    break;
                }

                case 12: {
                    double amount = readDouble("Enter data size to remove (GB): ");
                    if (!computer.isPowerOn()) {
                        System.out.println("Error: Turn the computer ON first.");
                    } else if (computer.removeData(amount)) {
                        System.out.println("Data removed successfully!");
                    } else {
                        System.out.println("Invalid removal! Size must be positive and <= "
                                + computer.getStorage().getUsedCapacity() + " GB.");
                    }
                    break;
                }

                case 0:
                    System.out.println("Exiting Computer System...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 0);

        input.close();
    }

    // ---------- Computer creation ----------

    // Lets the user build a computer with a specified CPU, RAM and Storage,
    // or use a default configuration.
    private static Computer createComputer() {

        System.out.println("1. Use default computer configuration");
        System.out.println("2. Create a custom computer");
        int option = readInt("Choose an option: ");

        if (option != 2) {
            Computer computer = new Computer("My Computer",
                    new CPU("Intel Core i5", 4, 3.2),
                    new RAM(16),
                    new Storage("SSD", 512));
            System.out.println("Default computer created.");
            return computer;
        }

        while (true) {
            try {
                String name = readLine("Computer name: ");

                String cpuModel = readLine("CPU model: ");
                int cores = readInt("Number of cores: ");
                double clock = readDouble("Clock speed (GHz): ");
                CPU cpu = new CPU(cpuModel, cores, clock);

                double ramSize = readDouble("RAM capacity (GB): ");
                RAM ram = new RAM(ramSize);

                String deviceName = readLine("Storage device name: ");
                double storageSize = readDouble("Storage capacity (GB): ");
                Storage storage = new Storage(deviceName, storageSize);

                Computer computer = new Computer(name, cpu, ram, storage);
                System.out.println("Computer \"" + computer.getComputerName()
                        + "\" created successfully!");
                return computer;

            } catch (IllegalArgumentException e) {
                // Constructors reject invalid values (e.g. negative capacities)
                System.out.println("Error: " + e.getMessage() + " Please try again.\n");
            }
        }
    }

    private static void printMenu() {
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
        while (true) {
            String line = readLine(prompt).trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
