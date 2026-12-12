


package phase2;

public abstract class Storage {

    private String deviceName;
    private int totalCapacity;
    private int usedCapacity;

    public Storage(String deviceName, int totalCapacity) {

        this.deviceName = deviceName;

        if (totalCapacity > 0)
            this.totalCapacity = totalCapacity;
        else
            this.totalCapacity = 1;

        usedCapacity = 0;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public int getTotalCapacity() {
        return totalCapacity;
    }

    public int getUsedCapacity() {
        return usedCapacity;
    }

    public int getAvailableCapacity() {
        return totalCapacity - usedCapacity;
    }

    public boolean storeData(int amount) {

        if (amount > 0 && amount <= getAvailableCapacity()) {
            usedCapacity += amount;
            return true;
        }

        return false;
    }

    public boolean removeData(int amount) {

        if (amount > 0 && amount <= usedCapacity) {
            usedCapacity -= amount;
            return true;
        }

        return false;
    }

    public abstract boolean readData(int amount);

    public abstract boolean writeData(int amount);

    public abstract int getReadSpeed();

    public abstract int getWriteSpeed();

    public void displaySpecifications() {

        System.out.println("\n===== Storage =====");
        System.out.println("Name: " + deviceName);
        System.out.println("Total: " + totalCapacity + " GB");
        System.out.println("Used: " + usedCapacity + " GB");
        System.out.println("Available: " + getAvailableCapacity() + " GB");
        System.out.println("Read speed: " + getReadSpeed() + " MB/s");
        System.out.println("Write speed: " + getWriteSpeed() + " MB/s");
    }
}