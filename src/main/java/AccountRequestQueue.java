class AccountRequest {
    String accountNumber;
    String username;
    double initialBalance;

    public AccountRequest(String accountNumber, String username, double initialBalance) {
        this.accountNumber = accountNumber;
        this.username = username;
        this.initialBalance = initialBalance;
    }
}

class RequestNode {
    AccountRequest data;
    RequestNode next;

    public RequestNode(AccountRequest data) {
        this.data = data;
        this.next = null;
    }
}

public class AccountRequestQueue {
    private RequestNode front;
    private RequestNode rear;

    public void enqueue(AccountRequest request) {
        RequestNode newNode = new RequestNode(request);

        if (rear == null) {
            front = rear = newNode;
            return;
        }

        rear.next = newNode;
        rear = newNode;
    }

    public AccountRequest dequeue() {
        if (front == null) {
            return null;
        }

        AccountRequest removed = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        return removed;
    }

    public void display() {
        if (front == null) {
            System.out.println("No pending account requests.");
            return;
        }

        System.out.println("Pending Account Requests:");
        RequestNode current = front;
        int index = 1;

        while (current != null) {
            System.out.println(index + ". Username: " + current.data.username +
                    ", Account Number: " + current.data.accountNumber +
                    ", Initial Balance: " + current.data.initialBalance);
            current = current.next;
            index++;
        }
    }
}
