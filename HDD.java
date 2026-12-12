

package phase2;

public class HDD extends Storage {

    public HDD(int totalCapacity) {
        super("HDD", totalCapacity);
    }

    public int getReadSpeed() {
        return 100;
    }

    public int getWriteSpeed() {
        return 80;
    }

    public boolean readData(int amount) {

        if (amount > 0 && amount <= getUsedCapacity()) {

            double time = amount * 1000.0 / getReadSpeed();

            System.out.println("HDD is spinning the disk and reading " + amount + " GB...");
            System.out.println("Time: " + time + " seconds");

            return true;
        }

        return false;
    }

    public boolean writeData(int amount) {

        if (storeData(amount)) {

            double time = amount * 1000.0 / getWriteSpeed();

            System.out.println("HDD is spinning the disk and writing " + amount + " GB...");
            System.out.println("Time: " + time + " seconds");

            return true;
        }

        return false;
    }
}