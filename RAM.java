


package phase2;

public class RAM {

    private int totalCapacity;
    private int usedMemory;

    public RAM(int totalCapacity) {

        if (totalCapacity > 0)
            this.totalCapacity = totalCapacity;
        else
            this.totalCapacity = 1;

        usedMemory = 0;
    }

    public int getTotalCapacity() {
        return totalCapacity;
    }

    public int getUsedMemory() {
        return usedMemory;
    }

    public int getAvailableMemory() {
        return totalCapacity - usedMemory;
    }

    public boolean allocateMemory(int amount) {

        if (amount > 0 && amount <= getAvailableMemory()) {
            usedMemory += amount;
            return true;
        }

        return false;
    }

    public boolean releaseMemory(int amount) {

        if (amount > 0 && amount <= usedMemory) {
            usedMemory -= amount;
            return true;
        }

        return false;
    }

    public void clear() {
        usedMemory = 0;
    }

    public void displaySpecifications() {

        System.out.println("\n===== RAM =====");
        System.out.println("Total: " + totalCapacity + " GB");
        System.out.println("Used: " + usedMemory + " GB");
        System.out.println("Available: " + getAvailableMemory() + " GB");
    }
}