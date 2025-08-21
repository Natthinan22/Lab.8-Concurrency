public class BankAccount {

    private int balance = 0;


    public synchronized void  deposit(int amount){
        if(amount > 0 ){
            balance += amount ;
        }
    }

    public  synchronized void withdraw(int amount){
        if(amount> 0){
            balance -= amount;
        }

    }
    
    public  int getBalance(){
            return balance;
        
    }

    
    
}
