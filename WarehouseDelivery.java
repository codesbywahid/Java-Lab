import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

/** Warehouse network: adjacency matrix + DFS + Binary Search. */
public class WarehouseDelivery {
    private final int[][] matrix;   // matrix[u][v] = distance in km, 0 = no road
    private final int n;

    public WarehouseDelivery(int warehouses) {
        n = warehouses;
        matrix = new int[n][n];
    }

    // Roads are two-way, so both cells are filled.
    public void addRoad(int u, int v, int km) {
        matrix[u][v] = km;
        matrix[v][u] = km;
    }

    public void printMatrix() {
        System.out.println("Adjacency Matrix (km):");
        System.out.print("    ");
        for (int i = 0; i < n; i++) System.out.printf("%4d", i);
        System.out.println();
        for (int i = 0; i < n; i++) {
            System.out.printf("%4d", i);
            for (int j = 0; j < n; j++) System.out.printf("%4d", matrix[i][j]);
            System.out.println();
        }
    }
    
    // DFS traversal: records each reachable warehouse once.
    private void dfs(int u, boolean[] visited, List<Integer> reached) {
        visited[u] = true;
        reached.add(u);
        for (int v = 0; v < n; v++)
            if (matrix[u][v] > 0 && !visited[v]) dfs(v, visited, reached);
    }

    public List<Integer> reachableFrom(int start) {
        List<Integer> reached = new ArrayList<>();
        dfs(start, new boolean[n], reached);
        return reached;
    }

    // Backtracking DFS: prints every simple path (no repeated warehouse).
    public void printAllPaths(int u, boolean[] onPath, String path, int km) {
        onPath[u] = true;
        for (int v = 0; v < n; v++) {
            if (matrix[u][v] > 0 && !onPath[v]) {
                String next = path + " -> " + v;
                int total = km + matrix[u][v];
                System.out.println("  " + next + "  (" + total + " km)");
                printAllPaths(v, onPath, next, total);
            }
        }
        onPath[u] = false;   // backtrack
    }

    // Binary Search on a sorted list; returns index or -1.
    public static int binarySearch(List<Integer> list, int key) {
        int low = 0, high = list.size() - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (list.get(mid) == key) return mid;
            if (list.get(mid) < key) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    // Reads an integer, asking again if the input is not a number.
    private static int readInt(Scanner in, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = in.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }
    public static void main(String[] args) {
        WarehouseDelivery g = new WarehouseDelivery(5);
        g.addRoad(0, 1, 5);
        g.addRoad(0, 2, 10);
        g.addRoad(1, 3, 3);
        g.addRoad(2, 3, 1);
        g.addRoad(3, 4, 2);
        g.printMatrix();

        Scanner in = new Scanner(System.in);
        int start = readInt(in, "\nEnter starting warehouse (0-4): ");
        while (start < 0 || start >= g.n)
            start = readInt(in, "Invalid ID. Enter 0-4: ");

        List<Integer> reached = g.reachableFrom(start);
        System.out.println("DFS visiting order: " + reached);

        System.out.println("All paths from warehouse " + start + ":");
        g.printAllPaths(start, new boolean[g.n], String.valueOf(start), 0);

        Collections.sort(reached);
        System.out.println("Sorted reachable list: " + reached);

        int target = readInt(in, "\nEnter warehouse ID to search: ");
        int index = binarySearch(reached, target);
        if (index >= 0)
            System.out.println("Warehouse " + target + " found at index " + index + ".");
        else
            System.out.println("Warehouse " + target + " is not reachable or does not exist.");
    }
}
