public class Account2_5 {
    private int id;
    private Customer2_5 customer;
    private double balance=0.0;
    public Account2_5(int id, Customer2_5 customer, double balance) {
        this.id = id;
        this.customer = customer;
        this.balance = balance;
    }
    public Account2_5(int id, Customer2_5 customer){
        this.id = id;
        this.customer = customer;
    }
    public int getId() {
        return id;
    }
    public Customer2_5 getCustomer() {
        return customer;
    }
    public String getCustomerName() {
        return customer.getName();
    }
    public double getBalance() {
        return balance;
    }
    public void setBalance(double balance) {
        this.balance = balance;
    }
    public String toString(){
        return customer.toString() + " balance=$" + String.format("%.2f", balance);
    }
    public  Account2_5 deposit(double amount){
        balance += amount;
        return this;
    }
    public  Account2_5 withdraw(double amount){
        if(balance >= amount){
            balance -= amount;
        }else {
            System.out.println("amount withdrawn exceeds the current balance!");
        }
        return this;
    }
}

