package BANK.EMPLOYEE;

import BANK.ACCOUNT.account;
import BANK.bank;

import java.util.ArrayList;

public class employee {

    private String username = "";
    private String type = "";
    private bank B;

    public employee(String username, String type, bank B){
        this.username = username;
        this.type = type;
        this.B = B;
    }

    public String Lookup(String username){

        account A = B.getAccount(username);

        if(A == null) return "Invalid operation: No account exists with username " + username;
        else return A.getUsername() + "'s current balance " + A.getDeposit() + "$\tloan " + A.getLoan() + "$";
    }

    public String changeInterestRate(String accountType, double value){

        if(! type.equals("Managing Director")) return "You don’t have permission for this operation";

        double[] temp = account.getDepositInterests();

        if(accountType.equals("Student")) temp[0] = value;
        else if(accountType.equals("Savings")) temp[2] = value;
        else temp[1] = value;

        account.setDepositInterests(temp);

        return "Changed interest rate for " + accountType + " to " + value;
    }

    public String seeInternalFund(){

        if(! type.equals("Managing Director")) return "You don’t have permission for this operation";

        return "Internal fund: " + B.getFund();
    }

    public String approveLoanRequest(String username){

        account A = B.getAccount(username);

        double requestedAmount = A.getLoanRequest();
        double fund = B.getFund();

        if(requestedAmount > fund) return "Invalid request: Insufficient fund";
        else{

            A.setLoan(A.getLoan() + requestedAmount);
            A.setDeposit(A.getDeposit() + requestedAmount);
            A.setLoanRequest(0);

            B.setFund(B.getFund() - requestedAmount);
            B.removeLoanRequest(username);
            return "Loan for " + username + " approved";
        }
    }

    public String approveLoanRequest(String[] arg){

        if(type.equals("Cashier")) return "You don’t have permission for this operation";

        String ret = "";
        ArrayList usernames = new ArrayList<String>();

        if(arg.length == 2){
            for(int i=0; i<B.getLoanRequest().size(); i++){
                String temp = (String) B.getLoanRequest().get(i);
                String[] temp2 = temp.split(" ");

                usernames.add(temp2[0]);
            }
        }
        else{
            for(int i=2; i<arg.length; i++) usernames.add(arg[i]);
        }

        for(int i=0; i<usernames.size(); i++){
            String temp = (String) usernames.get(i);
            ret += approveLoanRequest(temp) + "\n";
        }

        return ret;
    }

    public String showLoanRequests(){

        String ret = "\nLoan requests:\n";
        ArrayList loans = B.getLoanRequest();

        for(int i=1; i <= loans.size(); i++){
            ret += i + ". " + loans.get(i-1) + "\n";
        }
        ret += "\n";
        ret += "Enter names of accounts you want to approve\n";
        ret += "Leaving no name will approve all loan requests\n\n";

        return ret;
    }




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
}
