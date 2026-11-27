package transaction;

public class Account{
   public String acc_num;
   public double balance;
   
   public Account(String acc_num, double balance){
      this.acc_num = acc_num;
      this.balance = balance;
   }
   
   public void deposit(double amount){
      if(amount<0){
      System.out.println("Invalid value");
      }
      
      else{
         balance+=amount;
         System.out.println("Transaction Completed");
      }
   }
   
   public void withdrawl(double amount){
      if(amount<0) System.out.println("Invalid value");
      else if(amount>balance) System.out.println("Not enough balance");
      else{
      balance-=amount;
      System.out.println("Transaction Completed");
      
      }
      }
      
};