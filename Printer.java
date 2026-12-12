


package phase2;

public class Printer implements Connectable {

    private String name;
    private boolean connected;

    public Printer(String name) {

        this.name = name;
        this.connected = false;
    }

    public void connect() {
        connected = true;
    }

    public void disconnect() {
        connected = false;
    }

    public boolean isConnected() {
        return connected;
    }

    public String getName() {
        return name;
    }

    public void use() {
        System.out.println(name + ": Printing a document...");
    }
}