import BANK.ACCOUNT.account;
import BANK.ACCOUNT.fixedDeposit;
import BANK.ACCOUNT.savings;
import BANK.ACCOUNT.student;
import BANK.EMPLOYEE.employee;
import BANK.bank;

import java.util.Scanner;

import static java.lang.System.exit;

public class Main {


    //-1 means no logged user
    // 1 means a user
    // 2 means an employee

    private static int logged_in = -1;

    private static void printMenu(){

        if(logged_in == -1){
            System.out.println("1. Create Account => Create Account name, Account type, Initial deposit");
            System.out.println("2. Login => Open Account username" );
            System.out.println("3. Increase one year => INC");
            System.out.println("4. Exit => Exit");
            System.out.println();
            System.out.println();
        }
        else if(logged_in == 1){
            System.out.println("1. Deposit => Deposit amount");
            System.out.println("2. Withdraw => Withdraw amount" );
            System.out.println("3. Request loan => Request amount");
            System.out.println("4. Query deposit => Query");
            System.out.println("5. Logout => Close" );
            System.out.println();
            System.out.println();
        }
        else if(logged_in == 2){
            System.out.println("1. Lookup user => Lookup username");
            System.out.println("2. Show loans list => Show Loan" );
            System.out.println("3. Approve loan => Approve Loan" );
            System.out.println("4. Change interest rate => Change type, value");
            System.out.println("5. See internal fund => See");
            System.out.println("6. Logout => Close" );
            System.out.println();
            System.out.println();
        }

    }


    public static void main(String[] args) {


        System.out.println("\n");

        bank B = new bank("Buet-Cse", 50000000);
        account User = null;
        employee Employee = null;
        Scanner sc = new Scanner(System.in);
        String inp, temp[];

        System.out.println();


        while(true){

            printMenu();
            inp = sc.nextLine();
            temp = inp.split(" ");

            if(temp[0].equals("Close")){
                if(logged_in == -1) System.out.println("Invalid request\n");
                else if(logged_in == 1) System.out.println("Transaction Closed for " + User.getUsername() + "\n");
                else if(logged_in == 2) System.out.println("Operations for " + Employee.getUsername() + "S1 closed\n");

                logged_in = -1;
                User = null;
                Employee = null;
            }
            if(temp[0].equals("Exit")) exit(0);
            else if(temp[0].equals("Create")){

                if(!(logged_in == -1)) System.out.println("Invalid request\nLogout first\n\n");

                String username = temp[1];
                String type = temp[2];
                double dep = Double.valueOf(temp[3]);

                if(!(B.getAccount(username) == null))System.out.println("Account with this username already exists\n\n");
                else if(type.equals("FixedDeposit") && dep < 100000) System.out.println("Minimum initial deposit for fixed deposit accounts is 100000$\nAccount creation failed\n\n");
                else{
                    if(type.equals("Student")) {
                        User = new student(username, "Student", dep, B);
                        System.out.println("Student account for " + username + " Created; initial balance " + dep + "$\n\n");
                        logged_in = 1;
                    }
                    else if(type.equals("Savings")) {
                        User = new savings(username, "Savings", dep, B);
                        System.out.println("Savings account for " + username + " Created; initial balance " + dep + "$\n\n");
                        logged_in = 1;
                    }
                    else if(type.equals("FixedDeposit")) {
                        User = new fixedDeposit(username, "FixedDeposit", dep, B);
                        System.out.println("Fixed depoist account for " + username + " Created; initial balance " + dep + "$\n\n");
                        logged_in = 1;
                    }
                    else{
                        System.out.println("Invalid requests\n\n");
                    }
                }
            }
            else if(temp[0].equals("Open")){
                if(!(logged_in == -1)) System.out.println("Invalid request\nLogout first\n\n");

                User = B.getAccount(temp[1]);
                Employee = B.getEmployee(temp[1]);

                if(User == null && Employee == null) System.out.println("No account with this username exists\n\n");
                else if(Employee == null){

                    //user paise

                    logged_in = 1;
                    System.out.println("Welcome back, " + User.getUsername());

                }
                else if(User == null){

                    //employee paise

                    logged_in = 2;

                    if(Employee.getType().equals("Officer") || Employee.getType().equals("Managing Director")){
                        if(B.getLoanRequest().size() != 0) System.out.println(Employee.getUsername() + " active, there are loan approvals pending\n\n");
                        else System.out.println(Employee.getUsername() + " active\n\n");
                    }
                    else System.out.println(Employee.getUsername() + " active\n\n");
                }
            }
            else if(temp[0].equals("INC")){
                B.increaseYear();
                System.out.println("1 year passed\n\n");
            }
            else if(temp[0].equals("Deposit")){
                if(!(logged_in == 1)) {
                    System.out.println("Invalid operation\n\n");
                    continue;
                }

                String s = User.makeDeposit(Double.valueOf(temp[1]));
                System.out.println(s + "\n\n");
            }
            else if(temp[0].equals("Withdraw")){
                if(!(logged_in == 1)) {
                    System.out.println("Invalid operation\n\n");
                    continue;
                }

                String s = User.withdraw(Double.valueOf(temp[1]));
                System.out.println(s + "\n\n");
            }
            else if(temp[0].equals("Request")){
                if(!(logged_in == 1)) {
                    System.out.println("Invalid operation\n\n");
                    continue;
                }

                String s = User.requestLoan(Double.valueOf(temp[1]));
                System.out.println(s + "\n\n");
            }
            else if(temp[0].equals("Query")){
                if(!(logged_in == 1)) {
                    System.out.println("Invalid operation\n\n");
                    continue;
                }

                double dep = User.getDeposit();
                System.out.println("Current balance " + dep + "$\tloan " + User.getLoan() + "$\n\n");
            }
            else if(temp[0].equals("Lookup")){

                if(!(logged_in == 2)) {
                    System.out.println("You don’t have permission for this operation\n\n");
                    continue;
                }

                String s = Employee.Lookup(temp[1]);
                System.out.println(s + "\n\n");
            }
            else if(temp[0].equals("Approve")){

                if(!(logged_in == 2)){
                    System.out.println("You don’t have permission for this operation\n\n");
                    continue;
                }
                String s = Employee.approveLoanRequest(temp);
                System.out.println(s + "\n\n");
            }
            else if(temp[0].equals("Show")){

                if(!(logged_in == 2)){
                    System.out.println("You don’t have permission for this operation\n\n");
                    continue;
                }

                String s = Employee.showLoanRequests();
                System.out.println(s + "\n\n");
            }
            else if(temp[0].equals("Change")){

                if(!(logged_in == 2)) {
                    System.out.println("You don’t have permission for this operation\n\n");
                    continue;
                }

                String type = temp[1];
                double val = Double.valueOf(temp[2]);

                String s = Employee.changeInterestRate(type,val);
                System.out.println(s + "\n\n");
            }
            else if(temp[0].equals("See")){

                if(!(logged_in == 2)) {
                    System.out.println("You don’t have permission for this operation\n\n");
                    continue;
                }
                String s = Employee.seeInternalFund();
                System.out.println(s + "\n\n");

            }
        }
    }
}
