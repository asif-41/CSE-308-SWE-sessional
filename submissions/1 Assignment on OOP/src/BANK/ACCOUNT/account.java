package BANK.ACCOUNT;


import BANK.bank;
import java.time.LocalDate;

public abstract class account {

    private int key = -1;
    private static double depositInterests[] = {5, 15, 10};

    private String username = "";
    private String type = "";
    private double deposit = 0;
    private double loan = 0;
    private double loanRequest = 0;
    private double loanInterest = 0;
    private double serviceCharge = 0;

    private int serviceChargePaidTimes = 0;
    private int gotInterestTimes = 0;

    private double maxLoan = 0;
    private LocalDate creationDate = null;
    private int age = 0;

    bank B;


    //functions


    public abstract String makeDeposit(double deposit);
    public abstract String withdraw(double amount);

    private void applyYearlyChanges(){

        int time = age;
        double k;

        if(time == serviceChargePaidTimes && time == gotInterestTimes) return ;

        k = time - serviceChargePaidTimes;
        deposit -= k*serviceCharge;
        B.setFund(B.getFund() + k*serviceCharge);
        serviceChargePaidTimes = time;

        k = time - gotInterestTimes;
        deposit += ( depositInterests[key] * deposit * k) / 100;
        deposit -= (loanInterest * loan * k) / 100;
        gotInterestTimes = time;
    }

    public String requestLoan(double amount){

        if(loanRequest != 0) return "Invalid request: You already have a loan request pending";

        if(amount > maxLoan) return "Invalid request: You can request a loan of maximum " + maxLoan + "$";
        else if(amount + loan > maxLoan) return "Invalid request: You can request a loan of maximum " + maxLoan + "$, you already have " + loan + "% loan";
        else {
            loanRequest = amount;
            B.addLoanRequest(username, amount);

            return "Loan request successful, sent for approval";
        }
    }

    public String checkLoanStatus(){

        if(loanRequest != 0) return "Your loan request is not yet approved";
        else if(loanRequest == 0 && loan != 0) return "Your loan request was approved";
        else if(loanRequest==0 && loan == 0) return "You did not request for any loan";
        else return "Invalid request";
    }

    public void increaseYear(){
        age++;
    }





    //getter and setters

    public bank getB() {
        return B;
    }

    public void setB(bank b) {
        B = b;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getDeposit() {
        applyYearlyChanges();
        return deposit;
    }

    public void setDeposit(double deposit) {
        this.deposit = deposit;
    }

    public static double[] getDepositInterests() {
        return depositInterests;
    }

    public static void setDepositInterests(double[] depositInterests) {
        account.depositInterests = depositInterests;
    }

    public double getDepositInterest() {
        return depositInterests[key];
    }

    public double getLoan() {
        applyYearlyChanges();
        return loan;
    }

    public void setLoan(double loan) {
        this.loan = loan;
    }

    public double getLoanInterest() {
        return loanInterest;
    }

    public void setLoanInterest(double loanInterest) {
        this.loanInterest = loanInterest;
    }

    public double getMaxLoan() {
        return maxLoan;
    }

    public void setMaxLoan(double maxLoan) {
        this.maxLoan = maxLoan;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getServiceCharge() {
        return serviceCharge;
    }

    public void setServiceCharge(double serviceCharge) {
        this.serviceCharge = serviceCharge;
    }

    public double getLoanRequest() {
        return loanRequest;
    }

    public void setLoanRequest(double loanRequest) {
        this.loanRequest = loanRequest;
    }

    public int getKey() {
        return key;
    }

    public void setKey(int key) {
        this.key = key;
    }

    public int getServiceChargePaidTimes() {
        return serviceChargePaidTimes;
    }

    public void setServiceChargePaidTimes(int serviceChargePaidTimes) {
        this.serviceChargePaidTimes = serviceChargePaidTimes;
    }

    public int getGotInterestTimes() {
        return gotInterestTimes;
    }

    public void setGotInterestTimes(int gotInterestTimes) {
        this.gotInterestTimes = gotInterestTimes;
    }
}
