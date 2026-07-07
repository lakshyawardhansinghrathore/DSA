import java.util.Scanner;

public class July7Coding {
    
    static class Node {
        int data;
        Node next;
        
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static Node head = null;

    static void insertAtBeginning(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    static void insertAtEnd(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }

    static void insertAtPosition(int pos, int data) {
        Node newNode = new Node(data);
        
        if (pos == 1) {
            newNode.next = head;
            head = newNode;
            return;
        }
        
        Node temp = head;

        for (int i = 1; i < pos - 1 && temp != null; i++) {
            temp = temp.next;
        }
        
        if (temp != null) {
            newNode.next = temp.next;
            temp.next = newNode;
        }
    }

    static void printList() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println(); 
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        while (sc.hasNextInt()) {
            int choice = sc.nextInt();
            
            if (choice == 1) {
                int data = sc.nextInt();
                insertAtBeginning(data);
                
            } else if (choice == 2) {
                int data = sc.nextInt();
                insertAtEnd(data);
                
            } else if (choice == 3) {
                int pos = sc.nextInt();
                int data = sc.nextInt();
                insertAtPosition(pos, data);
                
            } else if (choice == 4) {
                printList();
                
            } else if (choice == 5) {
                System.out.println("Exiting");
                break;
                
            } else {
                System.out.println("Wrong choice");
            }
        }
        sc.close();
    }
}