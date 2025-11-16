public class TestBank {

    public static void main(String[] args) {

        // Create Checking account
        CheckingAccount ca = new CheckingAccount(1.5);

        ca.setFirstName("John");
        ca.setLastName("Doe");
        ca.setAccountID(12345);

        System.out.println("--- Initial Account ---");
        ca.displayAccount();

        // Deposits
        System.out.println("\n--- Deposit $200 ---");
        ca.deposit(200);
        ca.displayAccount();

        // Normal withdrawal
        System.out.println("\n--- Withdraw $50 ---");
        ca.processWithdrawal(50);
        ca.displayAccount();

        // Overdraft test
        System.out.println("\n--- Attempt to withdraw $300 (should overdraft) ---");
        ca.processWithdrawal(300);
        ca.displayAccount();

        // Another test account
        System.out.println("\n--- Second Checking Account Test ---");
        CheckingAccount ca2 = new CheckingAccount(0.75);
        ca2.setFirstName("Alice");
        ca2.setLastName("Smith");
        ca2.setAccountID(88888);
        ca2.deposit(100);
        ca2.processWithdrawal(150); // will overdraft
        ca2.displayAccount();
    }
}
