


package phase2;

public class Monitor implements Connectable {

    private String name;
    private boolean connected;

    public Monitor(String name) {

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
        System.out.println(name + ": Displaying the screen...");
    }
}