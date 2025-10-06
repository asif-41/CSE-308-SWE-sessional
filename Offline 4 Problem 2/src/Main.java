import Mediator.JCC;
import Mediator.Mediator;
import Organization.*;

import java.util.Scanner;

public class Main {

    public static Mediator jcc;
    public static Organization jwsa;
    public static Organization jpdc;
    public static Organization jrta;
    public static Organization jtrc;

    public static void main(String[] args) {

        jcc = new JCC();
        jwsa = new JWSA("JWSA", "WATER", null);
        jpdc = new JPDC("JPDC", "POWER", null);
        jrta = new JRTA("JRTA", "TRANSPORT", null);
        jtrc = new JTRC("JTRC", "TELECOM", null);


        Scanner sc = new Scanner(System.in);
        while(sc.hasNextLine()){
            String[] line = sc.nextLine().split(" ");

            String a = line[0];

            if(a.equals("Init")) init();
            else if(a.equals("JWSA")){

                String b = line[1];

                if(!b.equals("SERVE")) jwsa.requestService(b);
                else jwsa.serve();
            }
            else if(a.equals("JPDC")){

                String b = line[1];

                if(!b.equals("SERVE")) jpdc.requestService(b);
                else jpdc.serve();
            }
            else if(a.equals("JRTA")){

                String b = line[1];

                if(!b.equals("SERVE")) jrta.requestService(b);
                else jrta.serve();
            }
            else if(a.equals("JTRC")){

                String b = line[1];

                if(!b.equals("SERVE")) jtrc.requestService(b);
                else jtrc.serve();
            }
            else if(a.equals("EXIT")) break;
        }
    }


    public static void init(){

        jcc.addOrganization(jwsa);
        jcc.addOrganization(jpdc);
        jcc.addOrganization(jrta);
        jcc.addOrganization(jtrc);

        System.out.println("All four services are initiated through mediator\n");
    }
}
