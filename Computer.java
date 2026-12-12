


package phase2;

import java.util.ArrayList;

public class Computer {

    private String name;
    private CPU cpu;
    private RAM ram;
    private Storage storage;
    private boolean poweredOn;
    private ArrayList<Connectable> devices;

    public Computer(String name, CPU cpu, RAM ram, Storage storage) {

        this.name = name;
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;
        this.poweredOn = false;
        this.devices = new ArrayList<Connectable>();
    }

    public String getName() {
        return name;
    }

    public CPU getCpu() {
        return cpu;
    }

    public RAM getRam() {
        return ram;
    }

    public Storage getStorage() {
        return storage;
    }

    public boolean isPoweredOn() {
        return poweredOn;
    }

    public void powerOn() {
        poweredOn = true;
    }

    public void shutDown() {
        poweredOn = false;
    }

    public boolean replaceCpu(CPU newCpu) {

        if (poweredOn)
            return false;

        cpu = newCpu;
        return true;
    }

    public boolean replaceRam(RAM newRam) {

        if (poweredOn)
            return false;

        ram = newRam;
        return true;
    }

    public boolean replaceStorage(Storage newStorage) {

        if (poweredOn)
            return false;

        storage = newStorage;
        return true;
    }

    public boolean connectDevice(Connectable device) {

        if (device.isConnected())
            return false;

        device.connect();
        devices.add(device);
        return true;
    }

    public boolean disconnectDevice(int index) {

        if (index < 1 || index > devices.size())
            return false;

        Connectable device = devices.remove(index - 1);
        device.disconnect();
        return true;
    }

    public int getDevicesCount() {
        return devices.size();
    }

    public void displayDevices() {

        System.out.println("\n===== Connected Devices =====");

        if (devices.isEmpty()) {
            System.out.println("No devices connected.");
            return;
        }

        for (int i = 0; i < devices.size(); i++) {

            Connectable device = devices.get(i);

            System.out.println((i + 1) + ". " + device.getName());
        }
    }

    public void useDevices() {

        if (devices.isEmpty()) {
            System.out.println("No devices connected.");
            return;
        }

        for (Connectable device : devices)
            device.use();
    }

    public void displayPowerStatus() {

        if (poweredOn)
            System.out.println("Power: ON");
        else
            System.out.println("Power: OFF");
    }

    public void displaySpecifications() {

        System.out.println("\n===== Computer =====");
        System.out.println("Name: " + name);

        displayPowerStatus();

        cpu.displaySpecifications();
        ram.displaySpecifications();
        storage.displaySpecifications();
        displayDevices();
    }
}