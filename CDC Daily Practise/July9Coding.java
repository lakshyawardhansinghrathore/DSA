import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Stack;

public class July9Coding {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();
        int e = scanner.nextInt();


        List<List<Integer>> adjList = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adjList.add(new ArrayList<>());
        }


        for (int i = 0; i < e; i++) {
            int u = scanner.nextInt();
            int v = scanner.nextInt();
            adjList.get(u).add(v);
        }

        int startNode = scanner.nextInt();
        scanner.close();

        boolean[] visited = new boolean[n];
        Stack<Integer> stack = new Stack<>();
        
        stack.push(startNode);

        while (!stack.isEmpty()) {
            int current = stack.pop();


            if (!visited[current]) {
                visited[current] = true;
                System.out.print(current + " ");


                List<Integer> neighbors = adjList.get(current);
                

                for (int i = neighbors.size() - 1; i >= 0; i--) {
                    int neighbor = neighbors.get(i);
                    if (!visited[neighbor]) {
                        stack.push(neighbor);
                    }
                }
            }
        }
    }
}