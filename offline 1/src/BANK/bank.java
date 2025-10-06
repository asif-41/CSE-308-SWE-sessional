package BANK;

import BANK.ACCOUNT.account;
import BANK.EMPLOYEE.employee;

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class bank {

    private double fund = 10000000;
    private String name = "";

    ArrayList loanRequest = null;
    ArrayList accounts = null;
    ArrayList employees = null;


    //initializers


    public bank(String name){          //You are loading a bank
        this.name = name;

        loanRequest = new ArrayList<String>();
        accounts = new ArrayList<account>();
        employees = new ArrayList<employee>();

        loadData();
    }

    public bank(String name, double fund){    //You are making a new bank
        this.name = name;
        this.fund = fund;

        loanRequest = new ArrayList<String>();
        accounts = new ArrayList<account>();
        employees = new ArrayList<employee>();

        loadEmployees();
    }


    //operations of loan requests


    public void addLoanRequest(String username, double amount){
        loanRequest.add(username + " " + amount);
    }

    public String getLoanRequest(String username){

        String ret = "This user has no requested loan";

        for(int i=0; i<loanRequest.size(); i++){

            String temp = (String)loanRequest.get(i);
            String data[] = temp.split(" ");

            if(data[0].equals(username)){
                ret = temp;
                break;
            }
        }
        return ret;
    }

    public void removeLoanRequest(String username){

        for(int i=0; i<loanRequest.size(); i++){

            String temp = (String)loanRequest.get(i);
            String data[] = temp.split(" ");

            if(data[0].equals(username)){
                loanRequest.remove(i);
                break;
            }
        }
    }

    public void increaseYear(){
        for(int i=0; i<accounts.size(); i++){
            account temp = (account)accounts.get(i);
            temp.increaseYear();
        }
    }


    //operations of accounts


    public int getAccountIndex(String username){

        int ret = -1;

        for(int i=0; i<accounts.size(); i++){

            account cur = (account)accounts.get(i);

            if(cur.getUsername().equals(username)){
                ret = i;
                break;
            }
        }
        return ret;
    }

    public account getAccount(String username){

        account ret = null;
        int i = getAccountIndex(username);
        if(i != -1) ret = (account)accounts.get(i);

        return ret;
    }

    public String removeAccount(String username){

        int i = getAccountIndex(username);

        if(i == -1) return "No account with this username";
        else {
            accounts.remove(i);
            return "Removed account with this username";
        }
    }

    public boolean addAccount(account A){

        int i = getAccountIndex(A.getUsername());

        if(i != -1) return false;
        else{
            accounts.add(A);
            return true;
        }
    }



    //operations of employee
    private int getEmployeeIndex(String username){

        int ret = -1;

        for(int i=0; i<employees.size(); i++){

            employee cur = (employee) employees.get(i);

            if(cur.getUsername().equals(username)){
                ret = i;
                break;
            }
        }
        return ret;
    }

    public employee getEmployee(String username){

        employee ret = null;
        int i = getEmployeeIndex(username);
        if(i != -1) ret = (employee) employees.get(i);

        return ret;
    }




    //loading databases


    private void loadFund(){

        fund = 0;
        File f = new File("D:\\BUET-CSE\\3-1\\CSE 308\\offline1\\DATABASE\\bank.txt");

        try{
            Scanner sc = new Scanner(f);

            while(sc.hasNextLine()){
                String temp = sc.nextLine();
                String temp2[] = temp.split(" ");

                if(temp2[0].equals(name)){
                    fund = Integer.valueOf(temp2[1]);
                    break;
                }
            }

        }catch (Exception e){
            System.out.println("Exception in loading bank");
        }
    }

    public void loadAccounts(){

    }

    public void loadEmployees(){

        employees.add(new employee("MD", "Managing Director", this));

        employees.add(new employee("O1", "Officer", this));
        employees.add(new employee("O2", "Officer", this));

        employees.add(new employee("C1", "Cashier", this));
        employees.add(new employee("C2", "Cashier", this));
        employees.add(new employee("C3", "Cashier", this));
        employees.add(new employee("C4", "Cashier", this));
        employees.add(new employee("C5", "Cashier", this));

        System.out.println("Bank Created; MD, S1, S2, C1, C2, C3, C4, C5 created\n");
    }

    public void loadData(){
        loadFund();
        loadAccounts();
        loadEmployees();
    }



    //saving databases


    public void saveBank(){

    }

    public void saveAccounts(){

    }

    public void saveData(){
        saveBank();
        saveAccounts();
    }





    //getter and setters

    public ArrayList getEmployees() {
        return employees;
    }

    public void setEmployees(ArrayList employees) {
        this.employees = employees;
    }

    public double getFund() {
        return fund;
    }

    public void setFund(double fund) {
        this.fund = fund;
    }

    public ArrayList getLoanRequest() {
        return loanRequest;
    }

    public void setLoanRequest(ArrayList loanRequest) {
        this.loanRequest = loanRequest;
    }

    public ArrayList getAccounts() {
        return accounts;
    }

    public void setAccounts(ArrayList accounts) {
        this.accounts = accounts;
    }
}
