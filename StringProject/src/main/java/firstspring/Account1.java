package firstspring;

public class Account1 {
    private int accountNumber;
    private String accountHolderName;
    private double balance;
    private Bank bank;
    private AccountDAO accountDAO;

    public Account1(int accountNumber, String accountHolderName, double balance, Bank bank) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
        this.bank = bank;
    }

    public void setAccountDAO(AccountDAO accountDAO) {
        this.accountDAO = accountDAO;
    }

    public void displayAccountDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Balance: ₹" + balance);
        System.out.println(bank.getBankDetails());

        String accountType = accountDAO.fetchAccountType(accountNumber);
        System.out.println("Account Type: " + accountType);
    }
}