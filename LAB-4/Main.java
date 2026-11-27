import transaction.Account;
import report.TransactionReport;

public class Main{
   public static void main(String args[]){
      Account a = new Account("KA1234344", 9000);
      a.deposit(1000);
      a.withdrawl(2000);
      TransactionReport t = new TransactionReport();
      t.display(a);
      System.out.println("Submitted by: Apeksha Ashok Gaonkar - 1WA25CS038");

   }
}