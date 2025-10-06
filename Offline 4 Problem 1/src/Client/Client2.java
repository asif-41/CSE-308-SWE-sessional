package Client;

public class Client2 {

    public static void main(String[] arg){

        ClientToServer c = new ClientToServer("localhost", 440);
        new Thread(c).start();
    }
}
