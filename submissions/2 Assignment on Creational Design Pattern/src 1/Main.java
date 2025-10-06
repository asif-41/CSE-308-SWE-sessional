import TeaGasSystemClasses.TeaGasSystem;
import TeaGasSystemClasses.TeaGasSystemFactory;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        String packageName;
        String connectionName;
        String serverName;
        TeaGasSystem system;

        Scanner sc = new Scanner(System.in);

        while(true){
            system = null;

            System.out.println("Enter a package name: ");
            packageName = sc.nextLine();

            System.out.println("Enter a connection type: ");
            System.out.print("available options: ");

            if(packageName.equals("Silver") || packageName.equals("Gold")) System.out.println("Wifi, GSM");
            else if(packageName.equals("Platinum") || packageName.equals("Diamond")) System.out.println("Wifi, GSM, Ethernet");
            connectionName = sc.nextLine();

            System.out.println("Enter a server type: ");
            serverName = sc.nextLine();

            system = TeaGasSystemFactory.getTeaGasSystem(packageName, connectionName, serverName);
            print(system);

        }
    }

    private static void print(TeaGasSystem system){

        if(system == null){
            System.out.println("Invalid choices");
            return ;
        }
        System.out.println();
        System.out.println("Your system has been built");
        System.out.println("Package: " + system.getName());
        System.out.println("Micro controller: " + system.getMicroController().getName());
        System.out.println("Weight measurment: " + system.getWeightMeasurer().getName());
        System.out.println("Identification type: " + system.getMicroController().getIdentification());
        System.out.println("Storage type: " + system.getMicroController().getStorage());
        System.out.println("Display: " + system.getMicroController().getDisplay());
        System.out.println("Controller: " + system.getMicroController().getController());
        System.out.println("Connection: " + system.getConnection().getName());
        System.out.println("Server type: " + system.getWebServer().getName());
        System.out.println();
    }
}
