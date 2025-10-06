import Server.Server;

public class Main {

    public static void main(String[] args) {

        Server.server = null;

        Server server = new Server("localhost", 440);
        new Thread(server).start();
    }
}
