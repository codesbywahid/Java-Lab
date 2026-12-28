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

}