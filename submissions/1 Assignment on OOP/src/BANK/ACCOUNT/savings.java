package BANK.ACCOUNT;

import BANK.bank;

import java.time.LocalDate;

public class savings extends account {


    public savings(String username, String type, double dep, bank B){
        super.setUsername(username);
        super.setType("Savings");
        super.setKey(2);

        super.setServiceCharge(500);
        super.setLoan(0);
        super.setLoanInterest(10);
        super.setMaxLoan(10000);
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

        if(amount <= ase-1000){
            b.setFund(b.getFund() - amount);
            super.setDeposit(ase - amount);

            return "Transaction successful; current balanace " + getDeposit() + "$";
        }
        else return "Invalid transaction; current balance " + getDeposit() + "$";
    }
}
