class CheckingAccount extends BankAccount {

    private double overdraftLimit;

    CheckingAccount(String accountNumber, String holderName, double overdraftLimit) {
        super(accountNumber, holderName);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
            return;
        }

        if (getBalance() - amount < -overdraftLimit) {
            System.out.println("Overdraft limit exceeded");
            return;
        }

        setBalance(getBalance() - amount);
        if (getBalance() < 0) {
            System.out.println("Overdraft used");
        }
    }

    @Override
    public String getAccountDetails() {
        return "Checking Account #" + getAccountNumber() +
               ", Balance: $" + getBalance() +
               ", Limit: $" + overdraftLimit;
    }
}
