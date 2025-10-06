package Server;

import Subject.Subject;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;
import java.util.ArrayList;

public class ServerToClient extends Observer implements Runnable {

    private Socket socket;
    private String name;

    private DataOutputStream dataOutputStream;
    private DataInputStream dataInputStream;

    public ServerToClient(Socket socket, String name) {
        this.socket = socket;
        this.name = name;
        this.subjects = new ArrayList<Subject>();

        try{

            dataOutputStream = new DataOutputStream(socket.getOutputStream());
            dataOutputStream.flush();

            dataInputStream = new DataInputStream(socket.getInputStream());

        }catch (Exception e){

            System.out.println("Error in " + name + ", server to client constructor: " + e + "\n");
        }
    }

    @Override
    public void run() {

        sendMessage("setName " + name);
        sendInitialInfo();
        receiveMsg();
    }



    private void receiveMsg(){

        while(true){

            try{

                String s = (String) dataInputStream.readUTF();
                incomingMsg(s);

            }catch (Exception e){

                System.out.println("Error in " + name + ", receiving data in server side: " + e + "\n");
                close();
                break;
            }
        }

    }

    public void sendMessage(String msg){

        try{

            dataOutputStream.writeUTF(msg);
            dataOutputStream.flush();

        }catch (Exception e){

            System.out.println("Error in " + name + ", sending msg in server side: " + e + "\n");
            close();
        }
    }

    private void close(){
        try{
            System.out.println("Closing connection with " + name + "\n");

            dataInputStream.close();
            dataOutputStream.close();
            socket.close();
            Server.server.getConnections().remove(this);
        }catch (Exception e){

            System.out.println("Error in " + name + ", closing everything: " + e + "\n");
        }
    }






    private void sendInitialInfo(){

        String send = "showData \n";
        for(Subject x : Server.server.getSubjects()) send += x.toString() + "\n";

        sendMessage(send);
    }

    public void sendUpdate(String msg){

        String send = "stockUpdate \n" + msg;
        sendMessage(send);
    }

    private void showStocks(){

        String send = "showStocks \n";
        for(Subject x : subjects) send += x.toString() + "\n";

        sendMessage(send);
    }



    private void incomingMsg(String msg){

        String[] incoming = msg.split(" ");

        if(incoming[0].equals("setName")){

            System.out.println(name + " requested to change name to " + incoming[1] + "\n");
            name = incoming[1];
            sendMessage("setName " + name);
        }
        else if(incoming[0].equals("S")){

            System.out.println(name + " requested to subscribe stock " + incoming[1] + "\n");
            boolean success = Server.server.subscribe(this, incoming[1]);

            if(success) sendMessage("subscribeRequest \n" + "Subscribe request to " + incoming[1] + " has been granted");
            else sendMessage("subscribeRequest \n" + "Subscribe request to " + incoming[1] + " has failed");
        }
        else if(incoming[0].equals("U")){

            System.out.println(name + " requested to unsubscribe stock " + incoming[1] + "\n");
            boolean success = Server.server.unsubscribe(this, incoming[1]);

            if(success) sendMessage("unsubscribeRequest \n" + "Unsubscribe request to " + incoming[1] + " has been granted");
            else sendMessage("unsubscribeRequest \n" + "Unsubscribe request to " + incoming[1] + " has failed");
        }
        else if(incoming[0].equals("showStocks")){

            showStocks();
        }
        else{

            System.out.println("Invalid request from user: " + name);
            System.out.println("msg: " + msg + "\n");
        }
    }


    public ArrayList<Subject> getSubjects() {
        return subjects;
    }

    public String getName() {
        return name;
    }
}
