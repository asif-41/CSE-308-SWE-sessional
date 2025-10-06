package Client;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;
import java.util.Scanner;

public class ClientToServer implements Runnable {

    private String link;
    private int port;

    private Socket socket;
    private DataInputStream dataInputStream;
    private DataOutputStream dataOutputStream;


    private String name;


    public ClientToServer(String link, int port) {
        this.link = link;
        this.port = port;
        name = "";

        try{
            socket = new Socket(link, port);

            dataOutputStream = new DataOutputStream(socket.getOutputStream());
            dataOutputStream.flush();

            dataInputStream = new DataInputStream(socket.getInputStream());

        }catch (Exception e){

            System.out.println("Error in client " + name + ", constructor: " + e + "\n");
        }
    }

    @Override
    public void run() {

        System.out.println("Connection started\n");

        new Thread(new Runnable() {
            @Override
            public void run() {
                clientCMD();
            }
        }).start();

        new Thread(new Runnable() {
            @Override
            public void run() {
                receiveMessage();
            }
        }).start();
    }




    private void sendMessage(String msg){

        try{

            dataOutputStream.writeUTF(msg);
            dataOutputStream.flush();

        }catch (Exception e){

            System.out.println("Error in sending msg in client " + name + ": " + e + "\n");
            close();
        }
    }

    private void receiveMessage(){

        while(true){

            try{

                String s = (String) dataInputStream.readUTF();
                incomingMsg(s);

            }catch (Exception e){

                System.out.println("Error in receiving data in client " + name + ": " + e + "\n");
                close();
                break;
            }
        }
    }

    private void close(){
        try{
            System.out.println("Closing connection of " + name + "\n");

            dataInputStream.close();
            dataOutputStream.close();
            socket.close();
        }catch (Exception e){

            System.out.println("Error in " + name + ", closing everything: " + e + "\n");
        }
    }




    private void incomingMsg(String msg){

        String[] incoming = msg.split(" ");

        if(incoming[0].equals("setName")) {

            name = incoming[1];
            System.out.println("Name change request from server");
            System.out.println("Name changed to: " + name + "\n");
        }
        else if(incoming[0].equals("showData")) {

            System.out.println("Current stock data:\n");

            String[] data = msg.split("\n");
            for(int i=1; i<data.length; i++) System.out.println(data[i]);
            System.out.println();
        }
        else if(incoming[0].equals("subscribeRequest")){

            System.out.println(msg.split("\n")[1] + "\n");
        }
        else if(incoming[0].equals("unsubscribeRequest")){

            System.out.println(msg.split("\n")[1] + "\n");
        }
        else if(incoming[0].equals("stockUpdate")) {

            String[] data = msg.split("\n");
            for(int i=1; i<data.length; i++) System.out.println(data[i]);
            System.out.println();
        }
        else if(incoming[0].equals("showStocks")) {

            String[] data = msg.split("\n");
            for(int i=1; i<data.length; i++) System.out.println(data[i]);
            System.out.println();
        }
        else{

            System.out.println("Invalid request from user: " + name);
            System.out.println("msg: " + msg + "\n");
        }

    }

    private void outgoingMsg(String msg){

        String[] outgoing = msg.split(" ");

        if(outgoing.equals("showName")) System.out.println("User name: " + name + "\n");
        else if(outgoing.equals("showStocks")) sendMessage("showStocks");
        else sendMessage(msg);

    }



    private void clientCMD(){

        Scanner sc = new Scanner(System.in);
        String s;

        while(sc.hasNextLine()){

            s = sc.nextLine();
            outgoingMsg(s);
        }

    }
}
