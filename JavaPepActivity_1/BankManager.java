class BankManager {

    public static void main(String[] args) {

        BankAccount[] accounts = new BankAccount[2];

        accounts[0] = new SavingsAccount("12345", "Fida", 0.02);
        accounts[1] = new CheckingAccount("67890", "Ilyas", 500.0);

        accounts[0].deposit(200);
        accounts[1].withdraw(100);

        if (accounts[0] instanceof SavingsAccount) {
            SavingsAccount sa = (SavingsAccount) accounts[0];
            sa.applyInterest();
        }

        for (BankAccount acc : accounts) {
            System.out.println(acc.getAccountDetails());
        }
    }
}
