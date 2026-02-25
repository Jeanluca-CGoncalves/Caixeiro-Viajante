package functions;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.filechooser.FileNameExtensionFilter;
import file.FileManager;
import graphs.Matriz;
import functions.Backtracking;
import functions.Genetico;

public class ProgramExecution extends JFrame {

    private JTextArea outputArea;
    private JButton selectFileButton;
    private JButton runAlgorithmButton;
    private JLabel statusLabel;
    private File selectedFile;
    private Matriz graph;

    public ProgramExecution() {
        setTitle("Problema do Caixeiro Viajante");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        outputArea.setBackground(new Color(240, 240, 240));
        JScrollPane scrollPane = new JScrollPane(outputArea);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 10, 10));

        selectFileButton = new JButton("Selecionar Arquivo");
        selectFileButton.setFont(new Font("Arial", Font.BOLD, 14));
        selectFileButton.setBackground(new Color(0, 123, 255));
        selectFileButton.setForeground(Color.WHITE);
        selectFileButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                selectFile();
            }
        });

        runAlgorithmButton = new JButton("Executar Algoritmo");
        runAlgorithmButton.setFont(new Font("Arial", Font.BOLD, 14));
        runAlgorithmButton.setBackground(new Color(40, 167, 69));
        runAlgorithmButton.setForeground(Color.WHITE);
        runAlgorithmButton.setEnabled(false);
        runAlgorithmButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                runAlgorithm();
            }
        });

        buttonPanel.add(selectFileButton);
        buttonPanel.add(runAlgorithmButton);
        bottomPanel.add(buttonPanel, BorderLayout.NORTH);

        statusLabel = new JLabel("Status: Ocioso", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 14));
        statusLabel.setOpaque(true);
        statusLabel.setBackground(Color.LIGHT_GRAY);
        statusLabel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        bottomPanel.add(statusLabel, BorderLayout.SOUTH);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void selectFile() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new FileNameExtensionFilter("Arquivos de Texto (*.txt)", "txt"));
        int result = fileChooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) { // Corrigido
            selectedFile = fileChooser.getSelectedFile();
            outputArea.setText("Arquivo selecionado: " + selectedFile.getName() + "\n");
            runAlgorithmButton.setEnabled(true);
        }
    }

    private void runAlgorithm() {
        if (selectedFile == null) {
            JOptionPane.showMessageDialog(this, "Nenhum arquivo selecionado.", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        statusLabel.setText("Status: Em execução...");
        statusLabel.setBackground(new Color(255, 223, 186));
        statusLabel.repaint();

        ArrayList<String> file = FileManager.stringReader(selectedFile.getAbsolutePath());
        if (file == null) {
            JOptionPane.showMessageDialog(this, "Erro ao ler o arquivo.", "Erro", JOptionPane.ERROR_MESSAGE);
            statusLabel.setText("Status: Ocioso");
            statusLabel.setBackground(Color.LIGHT_GRAY);
            return;
        }

        int maxNumVertices;
        try {
            maxNumVertices = Integer.parseInt(file.get(0).trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Formato inválido para o número de vértices no arquivo.", "Erro", JOptionPane.ERROR_MESSAGE);
            statusLabel.setText("Status: Ocioso");
            statusLabel.setBackground(Color.LIGHT_GRAY);
            return;
        }

        try {
            graph = new Matriz(file, maxNumVertices); // Corrigido
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar o grafo: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            statusLabel.setText("Status: Ocioso");
            statusLabel.setBackground(Color.LIGHT_GRAY);
            return;
        }

        String[] options = { "Algoritmo Ótimo (Tentativa e Erro)", "Heurística (Algoritmo Genético)" };
        int choice = JOptionPane.showOptionDialog(this, "Selecione o algoritmo:", "Escolha do Algoritmo",
                JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);

        if (choice == -1) { // Verificação de cancelamento
            outputArea.append("Nenhum algoritmo selecionado.\n");
            statusLabel.setText("Status: Ocioso");
            statusLabel.setBackground(Color.LIGHT_GRAY);
            return;
        }

        long start = System.currentTimeMillis();
        long elapsed;

        switch (choice) {
            case 0:
                try {
                    Backtracking backtracking = new Backtracking(graph);
                    outputArea.append("\n=== Resultado do Backtracking ===\n");
                    outputArea.append("Menor Custo: " + backtracking.getCost() + "\n");
                    outputArea.append("Menor Caminho: " + backtracking.getPath() + "\n");
                } catch (Exception e) {
                    outputArea.append("Erro ao executar o Backtracking: " + e.getMessage() + "\n");
                }
                break;
            case 1:
                try {
                    Genetico ga = new Genetico(graph);
                    outputArea.append("\n=== Resultado do Algoritmo Genético ===\n");
                    outputArea.append("Menor Custo: " + ga.getCost() + "\n");
                    outputArea.append("Menor Caminho: " + ga.getPath() + "\n");
                } catch (Exception e) {
                    outputArea.append("Erro ao executar o Algoritmo Genético: " + e.getMessage() + "\n");
                }
                break;
        }

        elapsed = System.currentTimeMillis() - start;
        outputArea.append("\nTempo de Execução: " + elapsed + " ms\n");

        statusLabel.setText("Status: Ocioso");
        statusLabel.setBackground(Color.LIGHT_GRAY);
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new ProgramExecution().setVisible(true);
            }
        });
    }
}