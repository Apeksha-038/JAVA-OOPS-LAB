package report;
import transaction.Account;

public class TransactionReport{
   public void display(Account a){
        System.out.println("Account_no: "+a.acc_num);
        System.out.println("Balance: "+a.balance);

   }
}