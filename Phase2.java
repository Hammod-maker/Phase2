

package phase2;

import java.util.Scanner;

public class Phase2 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("===== Phase 2 =====");
        System.out.println("1. Default computer");
        System.out.println("2. New computer");
        System.out.print("Choose: ");

        int option = readInt(input);

        while (option != 1 && option != 2) {
            System.out.println("Invalid option.");
            option = readInt(input);
        }

        String name;
        CPU cpu;
        RAM ram;
        Storage storage;

        if (option == 1) {

            name = "My PC";
            cpu = new CPU("AMD Ryzen 5", 6, 3.9);
            ram = new RAM(8);
            storage = new HDD(1000);

        } else {

            System.out.print("Computer name: ");
            name = input.nextLine();

            cpu = readCpu(input);
            ram = readRam(input);
            storage = readStorage(input);
        }

        Computer pc = new Computer(name, cpu, ram, storage);

        int choice = -1;

        while (choice != 0) {

            System.out.println("\n===== Menu =====");
            System.out.println("1. Power on");
            System.out.println("2. Shut down");
            System.out.println("3. Computer information");
            System.out.println("4. RAM information");
            System.out.println("5. Allocate RAM");
            System.out.println("6. Release RAM");
            System.out.println("7. Storage information");
            System.out.println("8. Write data");
            System.out.println("9. Remove data");
            System.out.println("10. Power status");
            System.out.println("11. CPU information");
            System.out.println("12. Reset CPU");
            System.out.println("13. Read data");
            System.out.println("14. Replace storage");
            System.out.println("15. Replace RAM");
            System.out.println("16. Replace CPU");
            System.out.println("17. Connect device");
            System.out.println("18. Disconnect device");
            System.out.println("19. Display connected devices");
            System.out.println("20. Use connected devices");
            System.out.println("21. Storage polymorphism demo");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");
            choice = readInt(input);

            if (choice == 1) {

                pc.powerOn();
                System.out.println("Computer is ON.");

            } else if (choice == 2) {

                pc.shutDown();
                System.out.println("Computer is OFF.");

            } else if (choice == 3) {

                pc.displaySpecifications();

            } else if (choice == 4) {

                pc.getRam().displaySpecifications();

            } else if (choice == 5) {

                System.out.print("RAM amount: ");
                int amount = readInt(input);

                if (pc.getRam().allocateMemory(amount))
                    System.out.println("Done.");
                else
                    System.out.println("Wrong amount.");

            } else if (choice == 6) {

                System.out.print("RAM amount: ");
                int amount = readInt(input);

                if (pc.getRam().releaseMemory(amount))
                    System.out.println("Done.");
                else
                    System.out.println("Wrong amount.");

            } else if (choice == 7) {

                pc.getStorage().displaySpecifications();

            } else if (choice == 8) {

                System.out.print("Data size: ");
                int amount = readInt(input);

                if (pc.getStorage().writeData(amount))
                    System.out.println("Data stored.");
                else
                    System.out.println("Wrong amount.");

            } else if (choice == 9) {

                System.out.print("Data size: ");
                int amount = readInt(input);

                if (pc.getStorage().removeData(amount))
                    System.out.println("Data removed.");
                else
                    System.out.println("Wrong amount.");

            } else if (choice == 10) {

                pc.displayPowerStatus();

            } else if (choice == 11) {

                pc.getCpu().displaySpecifications();

            } else if (choice == 12) {

                pc.getCpu().resetRegisters();
                System.out.println("Done.");

            } else if (choice == 13) {

                System.out.print("Data size: ");
                int amount = readInt(input);

                if (!pc.getStorage().readData(amount))
                    System.out.println("Wrong amount.");

            } else if (choice == 14) {

                Storage newStorage = readStorage(input);

                if (pc.replaceStorage(newStorage))
                    System.out.println("Storage replaced.");
                else
                    System.out.println("Shut down the computer first.");

            } else if (choice == 15) {

                RAM newRam = readRam(input);

                if (pc.replaceRam(newRam))
                    System.out.println("RAM replaced.");
                else
                    System.out.println("Shut down the computer first.");

            } else if (choice == 16) {

                CPU newCpu = readCpu(input);

                if (pc.replaceCpu(newCpu))
                    System.out.println("CPU replaced.");
                else
                    System.out.println("Shut down the computer first.");

            } else if (choice == 17) {

                System.out.println("1. Printer");
                System.out.println("2. Keyboard");
                System.out.println("3. Monitor");
                System.out.print("Device type: ");
                int type = readInt(input);

                while (type < 1 || type > 3) {
                    System.out.println("Wrong input.");
                    type = readInt(input);
                }

                System.out.print("Device name: ");
                String deviceName = input.nextLine();

                Connectable device;

                if (type == 1)
                    device = new Printer(deviceName);
                else if (type == 2)
                    device = new Keyboard(deviceName);
                else
                    device = new Monitor(deviceName);

                if (pc.connectDevice(device))
                    System.out.println("Device connected.");
                else
                    System.out.println("Device is already connected.");

            } else if (choice == 18) {

                pc.displayDevices();

                if (pc.getDevicesCount() > 0) {

                    System.out.print("Device number: ");
                    int number = readInt(input);

                    if (pc.disconnectDevice(number))
                        System.out.println("Device disconnected.");
                    else
                        System.out.println("Wrong number.");
                }

            } else if (choice == 19) {

                pc.displayDevices();

            } else if (choice == 20) {

                pc.useDevices();

            } else if (choice == 21) {

                Storage[] drives = new Storage[2];
                drives[0] = new HDD(500);
                drives[1] = new SSD(500);

                for (int i = 0; i < drives.length; i++) {

                    System.out.println("\n--- " + drives[i].getDeviceName() + " ---");
                    drives[i].writeData(50);
                    drives[i].readData(50);
                }

            } else if (choice != 0) {

                System.out.println("Invalid option.");
            }
        }

        System.out.println("Goodbye.");
        input.close();
    }

    private static CPU readCpu(Scanner input) {

        System.out.print("CPU model: ");
        String model = input.nextLine();

        System.out.print("CPU cores: ");
        int cores = readInt(input);

        while (cores <= 0) {
            System.out.println("Wrong input.");
            cores = readInt(input);
        }

        System.out.print("CPU speed: ");
        double speed = readDouble(input);

        while (speed <= 0) {
            System.out.println("Wrong input.");
            speed = readDouble(input);
        }

        return new CPU(model, cores, speed);
    }

    private static RAM readRam(Scanner input) {

        System.out.print("RAM size: ");
        int ramSize = readInt(input);

        while (ramSize <= 0) {
            System.out.println("Wrong input.");
            ramSize = readInt(input);
        }

        return new RAM(ramSize);
    }

    private static Storage readStorage(Scanner input) {

        System.out.println("1. HDD");
        System.out.println("2. SSD");
        System.out.print("Storage type: ");
        int type = readInt(input);

        while (type != 1 && type != 2) {
            System.out.println("Wrong input.");
            type = readInt(input);
        }

        System.out.print("Storage size: ");
        int storageSize = readInt(input);

        while (storageSize <= 0) {
            System.out.println("Wrong input.");
            storageSize = readInt(input);
        }

        if (type == 1)
            return new HDD(storageSize);
        else
            return new SSD(storageSize);
    }

    private static int readInt(Scanner input) {

        while (!input.hasNextInt()) {
            System.out.println("Wrong input.");
            input.nextLine();
        }

        int number = input.nextInt();
        input.nextLine();

        return number;
    }

    private static double readDouble(Scanner input) {

        while (!input.hasNextDouble()) {
            System.out.println("Wrong input.");
            input.nextLine();
        }

        double number = input.nextDouble();
        input.nextLine();

        return number;
    }
}