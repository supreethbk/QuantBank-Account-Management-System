// Import all SQL classes (Connection, PreparedStatement, ResultSet etc.)
import java.sql.*;

// BankDAOImp implements BankDAO interface
public class BankDAOImp implements BankDAO {

    // Database URL (connect to MySQL bank_db)
    private static final String URL =
            "jdbc:mysql://localhost:3306/bank_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";

    // MySQL username
    private static final String USER = "root";

    // MySQL password (change this)
   private static final String PASSWORD = "2406";

    // This method creates and returns a database connection
    private Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASSWORD); // connect to DB
    }

    // ------------------- CREATE ACCOUNT -------------------
    @Override
    public void createAccount(BankDTO bank) {

        // SQL query to insert new account details
        String sql = "INSERT INTO accounts(name,email,phone,balance) VALUES(?,?,?,?)";

        // Try-with-resources automatically closes connection and statement
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            // Set values into SQL query placeholders
            pst.setString(1, bank.getName());     // set name
            pst.setString(2, bank.getEmail());    // set email
            pst.setString(3, bank.getPhone());    // set phone
            pst.setDouble(4, bank.getBalance());  // set balance

            // Execute insert query and get number of rows affected
            int rows = pst.executeUpdate();

            // If insertion is successful
            if (rows > 0) {

                // Get generated account number (AUTO_INCREMENT)
                ResultSet rs = pst.getGeneratedKeys();

                // If account number exists
                if (rs.next()) {
                    System.out.println(" Account Created Successfully!");
                    System.out.println("Your Account Number: " + rs.getInt(1)); // print account number
                }
            }

        } catch (Exception e) {
            System.out.println(" Error while creating account!");
            e.printStackTrace(); // print error details
        }
    }

    // ------------------- VIEW ACCOUNT -------------------
    @Override
    public void viewAccount(int accNo) {

        // SQL query to fetch account details
        String sql = "SELECT * FROM accounts WHERE acc_no=?";

        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            // Set account number into query
            pst.setInt(1, accNo);

            // Execute select query and store result
            ResultSet rs = pst.executeQuery();

            // If account exists
            if (rs.next()) {
                System.out.println("\n--- Account Details ---");
                System.out.println("Account No: " + rs.getInt("acc_no"));      // print acc_no
                System.out.println("Name      : " + rs.getString("name"));    // print name
                System.out.println("Email     : " + rs.getString("email"));   // print email
                System.out.println("Phone     : " + rs.getString("phone"));   // print phone
                System.out.println("Balance   : ₹" + rs.getDouble("balance"));// print balance
            } else {
                System.out.println(" Account Not Found!");
            }

        } catch (Exception e) {
            System.out.println(" Error while viewing account!");
            e.printStackTrace();
        }
    }

    // ------------------- DEPOSIT -------------------
    @Override
    public void deposit(int accNo, double amount) {

        // SQL query to add money to balance
        String sql = "UPDATE accounts SET balance = balance + ? WHERE acc_no=?";

        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            // Set deposit amount
            pst.setDouble(1, amount);

            // Set account number
            pst.setInt(2, accNo);

            // Execute update query
            int rows = pst.executeUpdate();

            // If account found and updated
            if (rows > 0) {
                System.out.println(" Deposit Successful!");
            } else {
                System.out.println(" Account Not Found!");
            }

        } catch (Exception e) {
            System.out.println(" Error while depositing!");
            e.printStackTrace();
        }
    }

    // ------------------- WITHDRAW -------------------
    @Override
    public void withdraw(int accNo, double amount) {

        // SQL query to check current balance
        String checkSql = "SELECT balance FROM accounts WHERE acc_no=?";

        // SQL query to subtract money from balance
        String withdrawSql = "UPDATE accounts SET balance = balance - ? WHERE acc_no=?";

        try (Connection con = getConnection()) {

            // Prepare statement for balance check
            PreparedStatement pst1 = con.prepareStatement(checkSql);

            // Set account number
            pst1.setInt(1, accNo);

            // Execute select query
            ResultSet rs = pst1.executeQuery();

            // If account not found
            if (!rs.next()) {
                System.out.println(" Account Not Found!");
                return; // stop method
            }

            // Get current balance from result
            double balance = rs.getDouble("balance");

            // If insufficient balance
            if (balance < amount) {
                System.out.println(" Insufficient Balance!");
                return; // stop method
            }

            // Prepare statement for withdrawal
            PreparedStatement pst2 = con.prepareStatement(withdrawSql);

            // Set withdraw amount
            pst2.setDouble(1, amount);

            // Set account number
            pst2.setInt(2, accNo);

            // Execute update query
            int rows = pst2.executeUpdate();

            // If withdrawal successful
            if (rows > 0) {
                System.out.println(" Withdraw Successful!");
            } else {
                System.out.println(" Withdraw Failed!");
            }

        } catch (Exception e) {
            System.out.println(" Error while withdrawing!");
            e.printStackTrace();
        }
    }

    // ------------------- DELETE ACCOUNT -------------------
    @Override
    public void deleteAccount(int accNo) {

        // SQL query to delete account
        String sql = "DELETE FROM accounts WHERE acc_no=?";

        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            // Set account number
            pst.setInt(1, accNo);

            // Execute delete query
            int rows = pst.executeUpdate();

            // If deleted successfully
            if (rows > 0) {
                System.out.println(" Account Deleted Successfully!");
            } else {
                System.out.println(" Account Not Found!");
            }

        } catch (Exception e) {
            System.out.println(" Error while deleting account!");
            e.printStackTrace();
        }
    }
}
