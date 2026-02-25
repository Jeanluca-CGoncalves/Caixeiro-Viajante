package graphs;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Matriz {
    public int[][] matrix;
    private int numVertices;

    public Matriz(ArrayList<String> file) {
        
        if (file.isEmpty()) {
            throw new IllegalArgumentException("O arquivo está vazio.");
        }

        
        this.numVertices = Integer.parseInt(file.get(0).trim());
        this.matrix = new int[numVertices][numVertices];
        loadGraph(file);
    }

    
    public Matriz(ArrayList<String> file, int numVertices) {
        
        if (numVertices <= 0) {
            throw new IllegalArgumentException("O número de vértices deve ser maior que zero.");
        }

        this.numVertices = numVertices;
        this.matrix = new int[numVertices][numVertices];
        loadGraph(file);
    }

    private void loadGraph(ArrayList<String> file) {
        
        for (int i = 1; i < file.size(); i++) {
            String line = file.get(i).trim();
            String[] parts = line.split("\\s+", 2); 

            if (parts.length < 2) {
                System.out.println("Aviso: A linha " + i + " do arquivo não contém arestas.");
                continue;
            }

            int src = Integer.parseInt(parts[0].trim());

            if (src < 0 || src >= numVertices) {
                System.out.println("Aviso: O vértice de origem " + src + " está fora dos limites da matriz.");
                continue;
            }

            String[] edges = parts[1].split(";");
            for (String edge : edges) {
                edge = edge.trim(); 
                if (edge.isEmpty()) {
                    continue; 
                }

                String[] edgeParts = edge.split("-");
                if (edgeParts.length != 2) {
                    System.out.println("Aviso: A aresta '" + edge + "' não está no formato correto (destino-peso).");
                    continue;
                }

                try {
                    int dest = Integer.parseInt(edgeParts[0].trim());
                    int weight = Integer.parseInt(edgeParts[1].trim());

                    if (dest >= 0 && dest < numVertices) {
                        matrix[src][dest] = weight;
                    } else {
                        System.out.println("Aviso: O destino " + dest + " está fora dos limites da matriz.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Aviso: A aresta '" + edge + "' contém valores inválidos (não são números).");
                }
            }
        }
    }

    public int getWeight(int src, int dest) {
        if (src < 0 || src >= numVertices || dest < 0 || dest >= numVertices) {
            throw new IllegalArgumentException("Os vértices de origem ou destino estão fora dos limites da matriz.");
        }
        return matrix[src][dest];
    }

    public int getNumVertices() {
        return numVertices;
    }

    public ArrayList<Integer> adjVertices(int node) {
        if (node < 0 || node >= numVertices) {
            throw new IllegalArgumentException("O nó " + node + " está fora dos limites da matriz.");
        }

        ArrayList<Integer> adjVertices = new ArrayList<>();
        for (int i = 0; i < matrix.length; i++) {
            if (matrix[node][i] > 0) { 
                adjVertices.add(i);
            }
        }
        return adjVertices;
    }

    public static ArrayList<String> readFile(String filePath) {
        ArrayList<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                lines.add(line);
            }
        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo: " + e.getMessage());
        }
        return lines;
    }

    public static void main(String[] args) {
        
        String filePath = "caminho/do/seu/arquivo.txt";

        ArrayList<String> file = readFile(filePath);

        Matriz graph = new Matriz(file);

        System.out.println("Número de vértices: " + graph.getNumVertices());
        System.out.println("Peso da aresta 0-1: " + graph.getWeight(0, 1));
    }
}