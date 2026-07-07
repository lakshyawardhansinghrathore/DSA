import java.util.Scanner;

class Node {
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class July7Codingg{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (scanner.hasNextInt()) {
            int n = scanner.nextInt();
            Node head = null;

            for (int i = 0; i < n; i++) {
                int customerId = scanner.nextInt();
                Node newNode = new Node(customerId);
                
                newNode.next = head;
                head = newNode;
            }

            if (head != null) {
                head = head.next;
            }

            Node current = head;
            while (current != null) {
                System.out.print(current.data);
            
                if (current.next != null) {
                    System.out.print(" ");
                }
                current = current.next;
            }
        }
        
        scanner.close();
    }
}