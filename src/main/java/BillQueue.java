class BillNode {
    String billName;
    BillNode next;

    public BillNode(String billName) {
        this.billName = billName;
        this.next = null;
    }
}

public class BillQueue {
    private BillNode front;
    private BillNode rear;

    public void enqueue(String billName) {
        BillNode newNode = new BillNode(billName);

        if (rear == null) {
            front = rear = newNode;
            return;
        }

        rear.next = newNode;
        rear = newNode;
    }

    public String dequeue() {
        if (front == null) {
            return null;
        }

        String removed = front.billName;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        return removed;
    }

    public void display() {
        if (front == null) {
            System.out.println("Bill queue is empty.");
            return;
        }

        System.out.println("Bill Payment Queue:");
        BillNode current = front;
        int index = 1;

        while (current != null) {
            System.out.println(index + ". " + current.billName);
            current = current.next;
            index++;
        }
    }
}