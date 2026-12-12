


package phase2;

public class SSD extends Storage {

    public SSD(int totalCapacity) {
        super("SSD", totalCapacity);
    }

    public int getReadSpeed() {
        return 550;
    }

    public int getWriteSpeed() {
        return 500;
    }

    public boolean readData(int amount) {

        if (amount > 0 && amount <= getUsedCapacity()) {

            double time = amount * 1000.0 / getReadSpeed();

            System.out.println("SSD is reading " + amount + " GB from flash memory...");
            System.out.println("Time: " + time + " seconds");

            return true;
        }

        return false;
    }

    public boolean writeData(int amount) {

        if (storeData(amount)) {

            double time = amount * 1000.0 / getWriteSpeed();

            System.out.println("SSD is writing " + amount + " GB to flash memory...");
            System.out.println("Time: " + time + " seconds");

            return true;
        }

        return false;
    }
}