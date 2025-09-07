public class BankAccount {
    private String accountHolder;
    private int accountNumber;
    private double balance;

    BankAccount(){
        this.accountHolder = "unknown";
        this.accountNumber = 0;
        this.balance = 0;
    }
    BankAccount(String accountHolder , int accountNumber , double balance){
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    public String getAccountHolder(){
        return accountHolder;
    }
    public int getAccountNumber(){
        return accountNumber;
    }
    public double getBalance(){
        return balance;
    }
    public void deposit(double amount){
        balance += amount;
    }
    public boolean withdraw(double amount){
        if(amount<=balance){
            balance -= amount;
            return true;
        }
        else return false;
    }
    public void displayInfo(){
        System.out.println("ACCOUNTHOLDER: "+accountHolder);
        System.out.println("ACCOUNTNUMBER: "+accountNumber);
        System.out.println("BALANCE: "+ balance);
    }
}
