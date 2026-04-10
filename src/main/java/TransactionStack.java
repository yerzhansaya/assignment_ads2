class TransactionNode {
    String data;
    TransactionNode next;

    public TransactionNode(String data) {
        this.data = data;
        this.next = null;
    }
}

public class TransactionStack {
    private TransactionNode top;

    public void push(String transaction) {
        TransactionNode newNode = new TransactionNode(transaction);
        newNode.next = top;
        top = newNode;
    }

    public String pop() {
        if (top == null) {
            return null;
        }

        String removed = top.data;
        top = top.next;
        return removed;
    }

    public String peek() {
        if (top == null) {
            return null;
        }

        return top.data;
    }

    public void display() {
        if (top == null) {
            System.out.println("Transaction history is empty.");
            return;
        }

        System.out.println("Transaction History:");
        TransactionNode current = top;
        int index = 1;

        while (current != null) {
            System.out.println(index + ". " + current.data);
            current = current.next;
            index++;
        }
    }
}
