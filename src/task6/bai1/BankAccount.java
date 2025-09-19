package task6.bai1;


public class BankAccount {
    private String accountNumber;
    private int balance;

    public BankAccount(String accountNumber, int balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    public void  deposit(int amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Bạn thêm " + amount + " với tài khoản " + accountNumber);
        }else{
            System.out.println("Số tiền nhập với tài khoản " + accountNumber + " khó hợp lệ!");
        }
    }

    public void withdraw(int amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println(" bạn rút " + amount + " với tài khoản " + accountNumber);
        }else{
            System.out.println("Số tiền rút với tài khoản " + accountNumber + " không hợp lệ!");
            
        }
    }
    public int getBalance() {
        return balance;
    }
    public String getAccountNumber() {
        return accountNumber;
    }
    public static void main(String[] args) {
        BankAccount bankAccount = new BankAccount("123456789", 1000);
        bankAccount.deposit(500);
        bankAccount.withdraw(200);
        System.out.println("Số tiền trong tài khoản " + bankAccount.getAccountNumber() + " la: " + bankAccount.getBalance());
    }
}
