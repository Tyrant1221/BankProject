public class CheckingAccount extends BankAccount {

    private double interestRate;

    public CheckingAccount(double interestRate) {
        super();
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    // Overdraft + fee processing
    public void processWithdrawal(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }

        super.withdrawal(amount);

        if (balance < 0) {
            balance -= 30; // overdraft fee
            System.out.println("** Overdraft detected! A $30 fee has been assessed. **");
        }
    }

    // Display with interest rate
    public void displayAccount() {
        accountSummary();
        System.out.printf("Interest Rate: %.2f%%\n", interestRate);
    }
}
