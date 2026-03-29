import java.util.Scanner;

class ATM {
    private Account account;
    private Scanner sc = new Scanner(System.in);

    public ATM(Account account) {
        this.account = account;
    }

    public void start() {
        if (authenticate()) {
            showMenu();
        } else {
            System.out.println("❌ Too many incorrect attempts. Card blocked.");
        }
    }

    private boolean authenticate() {
        int attempts = 3;

        while (attempts > 0) {
            System.out.print("Enter PIN: ");
            int inputPin = sc.nextInt();

            if (inputPin == account.getPin()) {
                System.out.println("✅ Welcome, " + account.getName());
                return true;
            } else {
                attempts--;
                System.out.println("❌ Wrong PIN! Attempts left: " + attempts);
            }
        }
        return false;
    }

    private void showMenu() {
        int choice;

        do {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    depositMoney();
                    break;
                case 3:
                    withdrawMoney();
                    break;
                case 4:
                    System.out.println("👋 Thank you for using ATM!");
                    break;
                default:
                    System.out.println("⚠ Invalid choice!");
            }

        } while (choice != 4);
    }

    private void checkBalance() {
        System.out.println("💰 Current Balance: ₹" + account.getBalance());
    }

    private void depositMoney() {
        System.out.print("Enter amount to deposit: ");
        double amount = sc.nextDouble();
        account.deposit(amount);
        System.out.println("✅ Deposit successful!");
    }

    private void withdrawMoney() {
        System.out.print("Enter amount to withdraw: ");
        double amount = sc.nextDouble();

        if (account.withdraw(amount)) {
            System.out.println("✅ Withdrawal successful!");
        } else {
            System.out.println("❌ Insufficient balance!");
        }
    }
}