package functions;

import java.util.ArrayList;
import graphs.Matriz;

public class Backtracking {

    private int[][] graph; 
    private int v; 
    private int[] bestCurrentPath; 
    private int lowerCostPath; 
    private long executionTime; 
    public Backtracking(Matriz g) {
        this.graph = g.matrix;
        this.v = g.matrix.length;
        this.bestCurrentPath = new int[v];
        this.lowerCostPath = Integer.MAX_VALUE;

        int[] solutionPath = new int[v];
        boolean[] available = new boolean[v];
        for (int i = 0; i < v; i++) {
            available[i] = true;
        }

        solutionPath[0] = 0;
        available[0] = false;

        long startTime = System.currentTimeMillis(); 
        btFunc(0, 1, available, solutionPath, 0);

        long endTime = System.currentTimeMillis(); 
        this.executionTime = endTime - startTime; 
    }

    private void btFunc(int node, int pos, boolean[] available, int[] solutionPath, int currentCost) {
        
        if (pos == v) {
            currentCost += graph[solutionPath[pos - 1]][0]; 

            if (currentCost < lowerCostPath) {
                lowerCostPath = currentCost;
                System.arraycopy(solutionPath, 0, bestCurrentPath, 0, v);
            }

            return;
        }

        for (int i = 0; i < v; i++) {
            if (available[i]) {
                solutionPath[pos] = i;
                available[i] = false;
                int newCost = currentCost + graph[node][i];

                if (newCost < lowerCostPath) {
                    btFunc(i, pos + 1, available, solutionPath, newCost);
                }

                available[i] = true;
            }
        }
    }

    public int getCost() {
        return lowerCostPath;
    }

    public String getPath() {
        if (bestCurrentPath == null || bestCurrentPath.length == 0) {
            return "Nenhum caminho encontrado.";
        }

        StringBuilder path = new StringBuilder();
        for (int i = 0; i < bestCurrentPath.length; i++) {
            path.append(bestCurrentPath[i]);
            if (i < bestCurrentPath.length - 1) {
                path.append(" - ");
            } else {
                path.append(" - ").append(bestCurrentPath[0]); 
            }
        }
        return path.toString();
    }

    public void printAnswer() {
        System.out.println("=== Resultados do Backtracking ===");
        System.out.println("Custo mínimo: " + lowerCostPath);
        System.out.println("Melhor caminho: " + getPath());

        long duration = executionTime;
        long seconds = (duration / 1000) % 60;
        long minutes = (duration / (1000 * 60)) % 60;
        long milliseconds = duration % 1000;

        System.out.println("\nTempo de execução: " + duration + " ms (" + minutes + " minutos, " + seconds + " segundos, " + milliseconds + " milissegundos)");
        System.out.println("========================================");
    }
}