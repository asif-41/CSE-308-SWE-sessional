package BANK.ACCOUNT;

import BANK.bank;
import java.time.LocalDate;

public class fixedDeposit extends account {

    public fixedDeposit(String username, String type, double dep, bank B){
        super.setUsername(username);
        super.setType("FixedDeposit");
        super.setKey(1);


        super.setServiceCharge(500);
        super.setLoan(0);
        super.setLoanInterest(10);
        super.setMaxLoan(100000);
        super.setAge(0);
        super.setB(B);

        super.setDeposit(dep);
        B.setFund(B.getFund() + dep);

        B.addAccount(this);

    }

    public String makeDeposit(double amount){

        bank b = super.getB();

        if(amount < 50000) return "Invalid transaction; cannot deposit less than 50000$ in fixed deposit accounts";

        super.setDeposit(super.getDeposit() + amount);
        b.setFund(b.getFund() + amount);

        return amount + "$ deposited; current balance " + getDeposit() + "$";
    }

    public String withdraw(double amount){

        bank b = super.getB();

        if(getAge() < 1) return "Transaction successful; current balanace " + getDeposit() + "$";

        double ase = super.getDeposit();

        if(amount <= ase && amount <= 10000){
            b.setFund(b.getFund() - amount);
            super.setDeposit(ase - amount);

            return "Transaction successful; current balanace " + getDeposit() + "$";
        }
        else return "Invalid transaction; current balance " + getDeposit() + "$";
    }
}
