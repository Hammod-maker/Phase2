


package phase2;

public class CPU {

    private String model;
    private int cores;
    private double clockSpeed;
    private int accumulator;
    private int programCounter;

    public CPU(String model, int cores, double clockSpeed) {

        this.model = model;

        if (cores > 0)
            this.cores = cores;
        else
            this.cores = 1;

        if (clockSpeed > 0)
            this.clockSpeed = clockSpeed;
        else
            this.clockSpeed = 1.0;

        accumulator = 0;
        programCounter = 0;
    }

    public void setCores(int cores) {

        if (cores > 0)
            this.cores = cores;
    }

    public void setClockSpeed(double clockSpeed) {

        if (clockSpeed > 0)
            this.clockSpeed = clockSpeed;
    }

    public void setAccumulator(int accumulator) {
        this.accumulator = accumulator;
    }

    public void setProgramCounter(int programCounter) {

        if (programCounter >= 0)
            this.programCounter = programCounter;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getCores() {
        return cores;
    }

    public double getClockSpeed() {
        return clockSpeed;
    }

    public int getAccumulator() {
        return accumulator;
    }

    public int getProgramCounter() {
        return programCounter;
    }

    public String getModel() {
        return model;
    }

    public void displaySpecifications() {

        System.out.println("\n===== CPU =====");
        System.out.println("Model: " + model);
        System.out.println("Cores: " + cores);
        System.out.println("Speed: " + clockSpeed + " GHz");
        System.out.println("Accumulator: " + accumulator);
        System.out.println("Program Counter: " + programCounter);
    }

    public void resetRegisters() {

        accumulator = 0;
        programCounter = 0;
    }
}