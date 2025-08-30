package OOPs;

class Account {
    private double balance;

    public void setBalance(double amount) {
        if (amount >= 0) {
            balance = amount;
        } else {
            System.out.println("Invalid input");
        }
    }

    public double getBalance() {
        return balance;
    }

}

public class GettersAndSetters {
    public static void main(String[] args) {
        Account balance = new Account();

        // setting balance with valid input
        balance.setBalance(2000000.001);
        System.out.println("The balance in your Account is: " + balance.getBalance());

        // setting balance with invalid input
        balance.setBalance(-100);
        System.out.println(balance.getBalance());
    }
}
