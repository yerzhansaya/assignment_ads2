public class ArrayStorageDemo {
    BankAccount[] fixedAccounts = new BankAccount[3];

    public void initializeAccounts() {
        fixedAccounts[0] = new BankAccount("001", "Zhansaya", 150000);
        fixedAccounts[1] = new BankAccount("002", "Aslan", 220000);
        fixedAccounts[2] = new BankAccount("003", "Erkenaz", 100000);
    }

    public void printAccounts() {
        System.out.println("=== Task 6: Predefined Accounts in Array ===");
        for (int i = 0; i < fixedAccounts.length; i++) {
            System.out.println((i + 1) + ". " + fixedAccounts[i]);
        }
    }

    public BankAccount[] getFixedAccounts() {
        return fixedAccounts;
    }
}