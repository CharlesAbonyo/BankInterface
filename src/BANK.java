import javax.swing.JOptionPane;

public class BANK {

    public static void main(String[] args) {
        // Initial setup
        String fullName = JOptionPane.showInputDialog("Enter Full Name");
        String accountNumber = JOptionPane.showInputDialog("Enter Account Number");
        String initialDepositStr = JOptionPane.showInputDialog("Enter Initial Deposit");
        
        // Convert deposit string to double for math
        double balance = Double.parseDouble(initialDepositStr);

        boolean exit = false;

        while (!exit) {
            // Main Menu Options
            String menu = "Welcome, " + fullName + "\n"
                        + "Account: " + accountNumber + "\n"
                        + "Current Balance: $" + balance + "\n\n"
                        + "1. Deposit Funds\n"
                        + "2. Withdraw Funds\n"
                        + "3. View Profile Details\n"
                        + "4. Exit\n\n"
                        + "Choose an option:";

            String choice = JOptionPane.showInputDialog(null, menu, "Bank Main Menu", JOptionPane.PLAIN_MESSAGE);

            if (choice == null || choice.equals("4")) {
                exit = true;
                break;
            }

            switch (choice) {
                case "1": // Deposit
                    String dAmount = JOptionPane.showInputDialog("Enter amount to deposit:");
                    if (dAmount != null) {
                        balance += Double.parseDouble(dAmount);
                        JOptionPane.showMessageDialog(null, "Deposit Successful!");
                    }
                    break;

                case "2": // Withdraw
                    String wAmount = JOptionPane.showInputDialog("Enter amount to withdraw:");
                    if (wAmount != null) {
                        double withdraw = Double.parseDouble(wAmount);
                        if (withdraw <= balance) {
                            balance -= withdraw;
                            JOptionPane.showMessageDialog(null, "Withdrawal Successful!");
                        } else {
                            JOptionPane.showMessageDialog(null, "Insufficient Funds!", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                    break;

                case "3": // Profile Details
                    String detail = "Customer Profile\n"
                                  + "--------------------------\n"
                                  + "Full Name: " + fullName + "\n"
                                  + "Account Number: " + accountNumber + "\n"
                                  + "Current Balance: $" + balance;
                    JOptionPane.showMessageDialog(null, detail, "Customer Detail", JOptionPane.INFORMATION_MESSAGE);
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Invalid Selection. Please try again.");
            }
        }

        JOptionPane.showMessageDialog(null, "Thank you for banking with us, " + fullName + "!");
    }
}