package Server;

import Subject.Stock;
import Subject.Subject;

import java.io.File;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Scanner;

public class Server implements Runnable {

    public static Server server;

    private String link;
    private int port;

    private int counter;

    ArrayList<Subject> subjects;

    ArrayList<ServerToClient> connections;
    ServerSocket serverSocket;


    public Server(String link, int port) {

        if(server == null) server = this;

        try{
            this.link = link;
            this.port = port;
            connections = new ArrayList<ServerToClient>();
            subjects = new ArrayList<Subject>();
            serverSocket = new ServerSocket(port);
            counter = 0;

            init();

        }catch (Exception e){
            System.out.println("Error in server constructor: " + e + "\n");
        }
    }

    private void init(){

        try{
            Scanner sc = new Scanner(new File("src/inp.txt"));

            while(sc.hasNextLine()){

                String line = sc.nextLine();
                String[] data = line.split(" ");

                subjects.add(new Stock(data[0], Integer.valueOf(data[1]), Double.valueOf(data[2])));
            }

        }catch (Exception e){

            System.out.println("Input file error in server: " + e + "\n");
        }
    }

    public ArrayList<Subject> getSubjects() {
        return subjects;
    }

    public ArrayList<ServerToClient> getConnections() {
        return connections;
    }


    @Override
    public void run() {

        new Thread(new Runnable() {
            @Override
            public void run() {

                startListener();
            }
        }).start();

        new Thread(new Runnable() {
            @Override
            public void run() {

                serverCMD();
            }
        }).start();
    }

    private void startListener(){

        System.out.println("Starting listener\n");

        while(true){

            try{

                Socket socket = serverSocket.accept();

                ServerToClient s = new ServerToClient(socket, "User" + counter);
                System.out.println("Connection established with " + s.getName() + "\n");
                counter++;

                connections.add(s);
                new Thread(s).start();

            }catch (Exception e){

                System.out.println("Error in serverSocket listening: " + e + "\n");
            }


        }

    }












    private Subject findSubjectWithName(String name){

        Subject ret = null;

        for(Subject x : subjects){

            if(x.getName().equals(name)){
                ret = x;
                break;
            }
        }

        return ret;
    }

    public boolean unsubscribe(Observer o, String stockName){

        Subject s = findSubjectWithName(stockName);
        if(s == null) return false;

        return s.detach(o);
    }

    public boolean subscribe(Observer o, String stockName){

        Subject s = findSubjectWithName(stockName);

        if(s == null) return false;

        return s.attach(o);
    }

    private void processInput(String msg){

        String[] inp = msg.split(" ");

        String cmd = inp[0];
        String name = inp[1];

        Subject s = findSubjectWithName(name);

        if(s == null) {
            System.out.println("Invalid request\n");
            return;
        }

        if(cmd.equals("I")) s.setPrice(s.getPrice() + Double.parseDouble(inp[2]));
        else if(cmd.equals("D")) s.setPrice(s.getPrice() - Double.parseDouble(inp[2]));
        else if(cmd.equals("C")) s.setCount(Integer.parseInt(inp[2]));
    }



    private void serverCMD(){

        Scanner sc = new Scanner(System.in);
        String s;

        while(sc.hasNextLine()){

            s = sc.nextLine();
            processInput(s);
        }
    }
}
