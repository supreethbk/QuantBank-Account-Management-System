// BankDAO is an interface that contains only method declarations (no logic)
public interface BankDAO {

    // Method to create a new account
    void createAccount(BankDTO bank);

    // Method to view account details using account number
    void viewAccount(int accNo);

    // Method to deposit amount into an account
    void deposit(int accNo, double amount);

    // Method to withdraw amount from an account
    void withdraw(int accNo, double amount);

    // Method to delete an account using account number
    void deleteAccount(int accNo);
}
