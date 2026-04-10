class AccountNode {
    BankAccount data;
    AccountNode next;

    public AccountNode(BankAccount data) {
        this.data = data;
        this.next = null;
    }
}

public class AccountLinkedList {
    private AccountNode head;

    public void add(BankAccount account) {
        AccountNode newNode = new AccountNode(account);

        if (head == null) {
            head = newNode;
            return;
        }
        AccountNode current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    public void displayAll() {
        if (head == null) {
            System.out.println("No accounts found.");
            return;
        }

        System.out.println("Accounts List:");
        AccountNode current = head;
        int index = 1;

        while (current != null) {
            System.out.println(index + ". " + current.data.username +
                    " - Balance: " + current.data.balance +
                    " - Account Number: " + current.data.accountNumber);
            current = current.next;
            index++;
        }
    }

    public BankAccount searchByUsername(String username) {
        AccountNode current = head;

        while (current != null) {
            if (current.data.username.equalsIgnoreCase(username)) {
                return current.data;
            }
            current = current.next;
        }

        return null;
    }

    public boolean deposit(String username, double amount) {
        BankAccount account = searchByUsername(username);

        if (account == null || amount <= 0) {
            return false;
        }

        account.balance += amount;
        return true;
    }

    public boolean withdraw(String username, double amount) {
        BankAccount account = searchByUsername(username);

        if (account == null || amount <= 0 || account.balance < amount) {
            return false;
        }

        account.balance -= amount;
        return true;
    }
}
