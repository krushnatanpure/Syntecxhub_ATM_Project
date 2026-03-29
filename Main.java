public class Main {
    public static void main(String[] args) {

        // Create account
        Account user = new Account("Krushna", 1234, 10000);

        // Start ATM
        ATM atm = new ATM(user);
        atm.start();
    }
}