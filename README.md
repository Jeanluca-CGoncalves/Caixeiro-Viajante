# 🚀 Problema do Caixeiro Viajante (TSP)
### Projeto e Análise de Algoritmos | Engenharia de Computação

Este projeto implementa soluções para o clássico **Problema do Caixeiro Viajante (Travelling Salesman Problem)** em Java. O objetivo é encontrar o ciclo Hamiltoniano de menor custo em um grafo ponderado, garantindo que todos os vértices sejam visitados exatamente uma vez antes de retornar à origem.

## 🧠 Abordagens Implementadas

Para resolver o problema (que é NP-Completo), o projeto utiliza duas estratégias distintas:

1.  **Algoritmo Ótimo (Tentativa e Erro / Backtracking):**
    * Explora exaustivamente as combinações possíveis para garantir o caminho mínimo absoluto.
    * Ideal para grafos pequenos, fornecendo a solução exata (ótimo global).
2.  **Heurística (Algoritmo Genético):**
    * Utiliza conceitos de evolução biológica (população, cruzamento, mutação e seleção).
    * Focado em encontrar soluções de alta qualidade (sub-ótimas) em um tempo computacional significativamente menor para grafos grandes.

## 📂 Estrutura do Projeto

* `src/graphs/`: Definição das estruturas de dados para Vértices, Arestas e Matriz de Adjacência.
* `src/functions/`: Core dos algoritmos (Backtracking e Genético).
* `src/file/`: Gerenciador de leitura de arquivos para processar os dados de entrada.
* `teste.txt`: Arquivo de exemplo seguindo o formato de entrada especificado.

## 📑 Formato de Entrada

O programa lê arquivos de texto onde a primeira linha indica o número de vértices $n$, seguida pelas conexões e pesos:
```text
5
0 0-40; 1-50;
1 1-45; 2-4;
...
