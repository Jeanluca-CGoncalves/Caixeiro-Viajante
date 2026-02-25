package functions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import graphs.Matriz;
import graphs.Matriz;

public class Genetico {

    private int[][] graph;
    private int populationSize;
    private double mutationRate;
    private int generations;
    private List<Integer> bestPath;
    private Random random;

    public Genetico(Matriz g) {
        this.graph = g.matrix;
        this.populationSize = 100; 
        this.mutationRate = 0.01;  
        this.generations = 5000;   
        this.random = new Random();
        
        this.bestPath = new ArrayList<>();
        
        this.bestPath = gaFunc();
    }
    
    public List<Integer> gaFunc() {
        List<List<Integer>> population = generateInitialPopulation();
        
        for (int generation = 0; generation < generations; generation++) {
            
            population = selectByTournament(population);
            
            population = orderCrossover(population);
            
            applyControlledMutation(population);
            
            preserveBestIndividual(population);
        }
        
        return getBestPath(population);
    }
    
    private List<List<Integer>> generateInitialPopulation() {
        List<List<Integer>> population = new ArrayList<>();

        for (int i = 0; i < populationSize; i++) {
            List<Integer> path = new ArrayList<>();
            
            for (int j = 0; j < graph.length; j++) {
                path.add(j);
            }
            
            Collections.shuffle(path, random);
            population.add(path);
        }

        return population;
    }
    
    private List<List<Integer>> selectByTournament(List<List<Integer>> population) {
        List<List<Integer>> newPopulation = new ArrayList<>();
        int tournamentSize = 5; 

        for (int i = 0; i < populationSize; i++) {
            List<Integer> bestInTournament = null;
            double bestFitness = Double.MAX_VALUE;

            for (int j = 0; j < tournamentSize; j++) {
                int randomIndex = random.nextInt(populationSize);
                List<Integer> candidate = population.get(randomIndex);
                double fitness = calculateFitness(candidate);

                if (fitness < bestFitness) {
                    bestFitness = fitness;
                    bestInTournament = candidate;
                }
            }

            newPopulation.add(new ArrayList<>(bestInTournament));
        }

        return newPopulation;
    }
    
    private List<List<Integer>> orderCrossover(List<List<Integer>> population) {
        List<List<Integer>> newPopulation = new ArrayList<>();

        for (int i = 0; i < populationSize; i += 2) {
            int cutPoint1 = random.nextInt(graph.length);
            int cutPoint2 = random.nextInt(graph.length);

            if (cutPoint1 > cutPoint2) {
                int temp = cutPoint1;
                cutPoint1 = cutPoint2;
                cutPoint2 = temp;
            }

            List<Integer> father1 = population.get(i);
            List<Integer> father2 = population.get(i + 1);

            List<Integer> son1 = new ArrayList<>(father1.subList(cutPoint1, cutPoint2));
            List<Integer> son2 = new ArrayList<>(father2.subList(cutPoint1, cutPoint2));

            for (int city : father2) {
                if (!son1.contains(city)) {
                    son1.add(city);
                }
            }

            for (int city : father1) {
                if (!son2.contains(city)) {
                    son2.add(city);
                }
            }

            newPopulation.add(son1);
            newPopulation.add(son2);
        }

        return newPopulation;
    }
    
    private void applyControlledMutation(List<List<Integer>> population) {
        for (List<Integer> path : population) {
            if (random.nextDouble() < mutationRate) {
                int index1 = random.nextInt(graph.length);
                int index2 = random.nextInt(graph.length);
                Collections.swap(path, index1, index2);
            }
        }
    }
    
    private void preserveBestIndividual(List<List<Integer>> population) {
        List<Integer> bestInPopulation = getBestPath(population);
        double bestFitness = calculateFitness(bestInPopulation);

        if (bestPath.isEmpty() || calculateFitness(bestPath) > bestFitness) {
            bestPath = new ArrayList<>(bestInPopulation);
        }

        int worstIndex = 0;
        double worstFitness = calculateFitness(population.get(0));

        for (int i = 1; i < populationSize; i++) {
            double fitness = calculateFitness(population.get(i));
            if (fitness > worstFitness) {
                worstFitness = fitness;
                worstIndex = i;
            }
        }

        population.set(worstIndex, new ArrayList<>(bestPath));
    }
    
    private List<Integer> getBestPath(List<List<Integer>> population) {
        List<Integer> bestPath = population.get(0);
        double bestFitness = calculateFitness(bestPath);

        for (List<Integer> path : population) {
            double fitness = calculateFitness(path);
            if (fitness < bestFitness) {
                bestPath = path;
                bestFitness = fitness;
            }
        }

        return bestPath;
    }
    
    private int calculateFitness(List<Integer> path) {
        if (path == null || path.isEmpty()) {
            throw new IllegalArgumentException("O caminho não pode ser nulo ou vazio.");
        }

        int fitness = 0;
        
        for (int i = 0; i < path.size() - 1; i++) {
            int currentCity = path.get(i);
            int nextCity = path.get(i + 1);
            fitness += graph[currentCity][nextCity];
        }
        
        fitness += graph[path.get(path.size() - 1)][path.get(0)];
        
        return fitness;
    }
    
    public int getCost() {
        return calculateFitness(bestPath);
    }
    
    public String getPath() {
        if (bestPath == null || bestPath.isEmpty()) {
            return "Nenhum caminho encontrado.";
        }

        StringBuilder path = new StringBuilder();
        for (int i = 0; i < bestPath.size(); i++) {
            path.append(bestPath.get(i));
            if (i < bestPath.size() - 1) {
                path.append(" - ");
            } else {
                path.append(" - ").append(bestPath.get(0)); 
            }
        }
        return path.toString();
    }
}