import java.util.Scanner;

public class ATM {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int pin = 2705;
        float balance = 100000.0f;
        int attempts = 0;
        int maxAttempts = 3;

        // PIN Verification
        while (attempts < maxAttempts) {
            System.out.print("Enter PIN: ");
            int enteredPin = input.nextInt();

            if (enteredPin == pin) {
                break;
            } else {
                attempts++;

                if (attempts == maxAttempts) {
                    System.out.println("Card is Blocked for 24 hours.");
                    input.close();
                    return;
                } else if (enteredPin < 1111 || enteredPin > 9999) {
                    System.out.println("PIN should be 4 digits");
                } else {
                    System.out.println("Wrong PIN. Try Again");
                }
            }
        }

        // ATM Operations
        while (true) {
            System.out.println("\n1. Withdraw");
            System.out.println("2. Deposit");
            System.out.println("3. Payment");
            System.out.print("Enter choice: ");
            int choice = input.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter amount to withdraw: ");
                    int withdrawAmount = input.nextInt();

                    if (withdrawAmount > 0 && withdrawAmount % 100 == 0 && withdrawAmount <= balance) {
                        balance -= withdrawAmount;
                        System.out.println("Withdrawal successful! New balance: " + balance);
                    } else if (withdrawAmount % 100 != 0) {
                        System.out.println("Invalid withdrawal amount. Amount should be multiple of 100");
                    } else {
                        System.out.println("Insufficient funds");
                    }
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: ");
                    int depositAmount = input.nextInt();

                    if (depositAmount > 0) {
                        balance += depositAmount;
                        System.out.println("Deposit successful! New balance: " + balance);
                    } else {
                        System.out.println("Invalid deposit amount.");
                    }
                    break;

                case 3:
                    System.out.print("Enter payment amount: ");
                    int paymentAmount = input.nextInt();

                    if (paymentAmount > 0 && paymentAmount % 100 == 0 && paymentAmount <= balance) {
                        balance -= paymentAmount;
                        System.out.println("Payment successful! New balance: " + balance);
                    } else if (paymentAmount % 100 != 0) {
                        System.out.println("Amount should be in the multiples of 100");
                    } else {
                        System.out.println("Insufficient funds");
                    }
                    break;

                default:
                    System.out.println("Invalid option. Please choose again.");
                    continue;
            }
            break;
        }

        input.close();
    }
}
