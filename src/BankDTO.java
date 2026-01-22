// BankDTO class is used to transfer data between Main and DAO
public class BankDTO {

    // Private variables (Encapsulation)
    private int accNo;        // account number
    private String name;      // customer name
    private String email;     // customer email
    private String phone;     // customer phone number
    private double balance;   // account balance

    // Default constructor (no arguments)
    public BankDTO() {
    }

    // Parameterized constructor (without account number)
    public BankDTO(String name, String email, String phone, double balance) {
        this.name = name;         // assign name
        this.email = email;       // assign email
        this.phone = phone;       // assign phone
        this.balance = balance;   // assign balance
    }

    // Parameterized constructor (with account number)
    public BankDTO(int accNo, String name, String email, String phone, double balance) {
        this.accNo = accNo;       // assign account number
        this.name = name;         // assign name
        this.email = email;       // assign email
        this.phone = phone;       // assign phone
        this.balance = balance;   // assign balance
    }

    // Getter for account number
    public int getAccNo() {
        return accNo; // return account number
    }

    // Setter for account number
    public void setAccNo(int accNo) {
        this.accNo = accNo; // set account number
    }

    // Getter for name
    public String getName() {
        return name; // return name
    }

    // Setter for name
    public void setName(String name) {
        this.name = name; // set name
    }

    // Getter for email
    public String getEmail() {
        return email; // return email
    }

    // Setter for email
    public void setEmail(String email) {
        this.email = email; // set email
    }

    // Getter for phone
    public String getPhone() {
        return phone; // return phone
    }

    // Setter for phone
    public void setPhone(String phone) {
        this.phone = phone; // set phone
    }

    // Getter for balance
    public double getBalance() {
        return balance; // return balance
    }

    // Setter for balance
    public void setBalance(double balance) {
        this.balance = balance; // set balance
    }
}
