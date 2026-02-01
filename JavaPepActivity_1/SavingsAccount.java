class SavingsAccount extends BankAccount {

    private double interestRate;

    SavingsAccount(String accountNumber, String holderName, double interestRate) {
        super(accountNumber, holderName);
        this.interestRate = interestRate;
    }

    public void applyInterest() {
        double interest = getBalance() * interestRate;
        setBalance(getBalance() + interest);
    }

    @Override
    public String getAccountDetails() {
        return "Savings Account #" + getAccountNumber() +
               ", Balance: $" + getBalance() +
               ", Rate: " + (interestRate * 100) + "%";
    }
}
