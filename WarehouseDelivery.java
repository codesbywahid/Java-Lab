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