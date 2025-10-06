package BANK.ACCOUNT;

import BANK.bank;

import java.time.LocalDate;
import java.util.Date;

public class student extends account {

    public student(String username, String type, double dep, bank B){
        super.setUsername(username);
        super.setType("Student");
        super.setKey(0);


        super.setServiceCharge(0);
        super.setLoan(0);
        super.setLoanInterest(10);
        super.setMaxLoan(1000);
        super.setAge(0);
        super.setB(B);


        super.setDeposit(dep);
        B.setFund(B.getFund() + dep);

        B.addAccount(this);

    }

    public String makeDeposit(double amount){

        bank b = super.getB();

        super.setDeposit(super.getDeposit() + amount);
        b.setFund(b.getFund() + amount);

        return amount + "$ deposited; current balance " + getDeposit() + "$";
    }

    public String withdraw(double amount){

        bank b = super.getB();

        double ase = super.getDeposit();

        if(amount <= ase && amount <= 10000){
            b.setFund(b.getFund() - amount);
            super.setDeposit(ase - amount);

            return "Transaction successful; current balanace " + getDeposit() + "$";
        }
        else return "Invalid transaction; current balance " + getDeposit() + "$";
    }

}
