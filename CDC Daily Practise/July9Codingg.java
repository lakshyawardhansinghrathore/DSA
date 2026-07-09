import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class July9Codingg {

    static class Node {
        int vertex;
        int dist;

        Node(int v, int d) {
            vertex = v;
            dist = d;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int boardSize = 30; 
        int[] move = new int[boardSize + 1];

        for (int i = 0; i <= boardSize; i++) {
            move[i] = -1;
        }


        for (int i = 0; i < 4; i++) {
            if (scanner.hasNextInt()) {
                int start = scanner.nextInt();
                int end = scanner.nextInt();
                move[start] = end;
            }
        }

        for (int i = 0; i < 4; i++) {
            if (scanner.hasNextInt()) {
                int start = scanner.nextInt();
                int end = scanner.nextInt();
                move[start] = end;
            }
        }
        
        scanner.close();

        int minThrows = getMinDiceThrows(move, boardSize);
        System.out.println("Min Dice throws required is " + minThrows);
    }

    static int getMinDiceThrows(int[] move, int n) {
        boolean[] visited = new boolean[n + 1];
        Queue<Node> queue = new LinkedList<>();


        queue.add(new Node(1, 0));
        visited[1] = true;
        
        Node current = new Node(1, 0);

        while (!queue.isEmpty()) {
            current = queue.poll();
            int v = current.vertex;

            if (v == n) {
                break;
            }

            for (int j = 1; j <= 6; j++) {
                int next = v + j;


                if (next <= n && !visited[next]) {
                    visited[next] = true;
                    Node nextNode = new Node(0, current.dist + 1);


                    if (move[next] != -1) {
                        nextNode.vertex = move[next];
                    } else {
                        nextNode.vertex = next;
                    }
                    
                    queue.add(nextNode);
                }
            }
        }
        
        return current.dist;
    }
}