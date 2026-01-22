import java.util.Scanner; // Scanner is used to take input from user

public class Main {

    public static void main(String[] args) {

        // Create object of DAO implementation class
        BankDAO dao = new BankDAOImp();

        // Scanner object for user input
        Scanner sc = new Scanner(System.in);

        // Infinite loop to show menu repeatedly
        while (true) {

            // Print menu options
            System.out.println("\n====== QUANTBANK: ACCOUNT MANAGEMENT SYSTEM ======");
            System.out.println("1. Create Account");
            System.out.println("2. View Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Delete Account");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            // Take user choice
            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            // Switch case based on user choice
            switch (choice) {

                case 1:
                    // Take input for creating account
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();

                    // Store user input in DTO object
                    BankDTO bank = new BankDTO(name, email, phone, balance);

                    // Call DAO method to insert into database
                    dao.createAccount(bank);
                    break;

                case 2:
                    // Take account number input
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();

                    // Call DAO method to view account details
                    dao.viewAccount(accNo);
                    break;

                case 3:
                    // Take account number for deposit
                    System.out.print("Enter Account Number: ");
                    int depAcc = sc.nextInt();

                    // Take deposit amount
                    System.out.print("Enter Deposit Amount: ");
                    double depAmt = sc.nextDouble();

                    // Call deposit method
                    dao.deposit(depAcc, depAmt);
                    break;

                case 4:
                    // Take account number for withdraw
                    System.out.print("Enter Account Number: ");
                    int wAcc = sc.nextInt();

                    // Take withdraw amount
                    System.out.print("Enter Withdraw Amount: ");
                    double wAmt = sc.nextDouble();

                    // Call withdraw method
                    dao.withdraw(wAcc, wAmt);
                    break;

                case 5:
                    // Take account number to delete
                    System.out.print("Enter Account Number: ");
                    int delAcc = sc.nextInt();

                    // Call delete method
                    dao.deleteAccount(delAcc);
                    break;

                case 6:
                    // Exit program
                    System.out.println("Thank you!");
                    sc.close(); // close scanner
                    return; // stop main program

                default:
                    // If user enters wrong option
                    System.out.println(" Invalid choice!");
            }
        }
    }
}
