package com.ifrn.View;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import com.ifrn.Model.Vertices;
import com.ifrn.Service.*;

public class VisualizadorGrid extends JFrame {
    private DadosMap mapa;
    private final BuscarMenorCaminho buscador = new BuscarMenorCaminho();
    private final Set<Vertices> exploradosVisiveis = new HashSet<>();
    private final Set<Vertices> caminhoFinal = new HashSet<>();
    private final JLabel statusLabel = new JLabel("Escolha um algoritmo para iniciar.");
    private final JPanel painelGrid;
    private int tamanhoCelula = 35;
    private Timer timer;

    public VisualizadorGrid(DadosMap mapa) {
        this.mapa = mapa;
        setTitle("Pathfinding usando Dijkstra");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        painelGrid = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                char[][] matriz = VisualizadorGrid.this.mapa.matriz();
                for (int i = 0; i < matriz.length; i++) {
                    for (int j = 0; j < matriz[0].length; j++) {
                        Vertices v = new Vertices(i, j);
                        char c = matriz[i][j];

                        if (c == '#') {
                            g.setColor(Color.BLACK);
                        } else if (VisualizadorGrid.this.mapa.inicios().contains(v)) {
                            g.setColor(Color.RED);
                        } else if (v.equals(VisualizadorGrid.this.mapa.fim())) {
                            g.setColor(Color.GREEN);
                        } else if (caminhoFinal.contains(v)) {
                            g.setColor(Color.YELLOW);
                        } else if (exploradosVisiveis.contains(v)) {
                            g.setColor(new Color(135, 206, 250));
                        } else if (c == '~') {
                            g.setColor(new Color(190, 170, 140));
                        } else {
                            g.setColor(Color.WHITE);
                        }

                        g.fillRect(j * tamanhoCelula, i * tamanhoCelula, tamanhoCelula, tamanhoCelula);
                        g.setColor(Color.LIGHT_GRAY);
                        g.drawRect(j * tamanhoCelula, i * tamanhoCelula, tamanhoCelula, tamanhoCelula);
                    }
                }
            }
        };

        atualizarTamanhoGrid();

        JButton btnBuscar = new JButton("Buscar caminho");
        JButton btnAtivarA = new JButton("Ativar A*");
        JButton btnLimpar = new JButton("Limpar");
        JButton btnCarregar = new JButton("Carregar Mapa");

        btnBuscar.addActionListener(e -> executar(0.0));
        btnAtivarA.addActionListener(e -> executar(1.0));
        btnLimpar.addActionListener(e -> limpar());
        btnCarregar.addActionListener(e -> carregarNovoMapa());

        JPanel topo = new JPanel();
        topo.add(btnBuscar);
        topo.add(btnAtivarA);
        topo.add(btnLimpar);
        topo.add(btnCarregar);

        statusLabel.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));

        add(topo, BorderLayout.NORTH);
        add(painelGrid, BorderLayout.CENTER);
        add(statusLabel, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
    }

    private void atualizarTamanhoGrid() {
        int linhas = mapa.matriz().length;
        int colunas = mapa.matriz()[0].length;
        tamanhoCelula = Math.min(35, Math.max(20, 650 / Math.max(linhas, colunas)));
        painelGrid.setPreferredSize(new Dimension(colunas * tamanhoCelula, linhas * tamanhoCelula));
    }

    private void limpar() {
        if (timer != null) timer.stop();
        exploradosVisiveis.clear();
        caminhoFinal.clear();
        statusLabel.setText("Grid limpo.");
        painelGrid.repaint();
    }

    private void carregarNovoMapa() {
        JFileChooser chooser = new JFileChooser(".");
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File arquivo = chooser.getSelectedFile();
            try {
                this.mapa = new LerArquivos().lerMapa(arquivo.getAbsolutePath());
                limpar();
                atualizarTamanhoGrid();
                pack();
                setLocationRelativeTo(null);
                statusLabel.setText("Mapa carregado: " + arquivo.getName());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro ao ler mapa: " + ex.getMessage());
            }
        }
    }

    private void executar(double pesoHeuristica) {
        if (timer != null) timer.stop();
        exploradosVisiveis.clear();
        caminhoFinal.clear();

        String modo = pesoHeuristica > 0 ? "Dijkstra + A*" : "Dijkstra";
        List<ResultadoBusca> resultados = new ArrayList<>();
        int maxPassos = 0;
        int totalExplorados = 0;
        int alcancaram = 0;
        double somaCustos = 0.0;

        for (Vertices inicio : mapa.inicios()) {
            ResultadoBusca res = buscador.buscar(mapa.grafo(), inicio, mapa.fim(), pesoHeuristica);
            resultados.add(res);
            maxPassos = Math.max(maxPassos, res.explorados().size());
            totalExplorados += res.explorados().size();
            if (!res.caminho().isEmpty()) {
                alcancaram++;
                somaCustos += res.custoTotal();
            }
        }

        final int limitePassos = maxPassos;
        final int exploradosFinais = totalExplorados;
        final int totalAlcancaram = alcancaram;
        final double custoFinal = somaCustos;
        final int totalInimigos = mapa.inicios().size();
        final int[] passo = {0};

        timer = new Timer(25, e -> {
            if (passo[0] < limitePassos) {
                for (ResultadoBusca res : resultados) {
                    if (passo[0] < res.explorados().size()) {
                        exploradosVisiveis.add(res.explorados().get(passo[0]));
                    }
                }
                passo[0]++;
                painelGrid.repaint();
            } else {
                for (ResultadoBusca res : resultados) {
                    caminhoFinal.addAll(res.caminho());
                }
                painelGrid.repaint();
                if (totalAlcancaram == 0) {
                    statusLabel.setText(String.format(
                        "%s | Nenhum inimigo alcançou o alvo | Nós explorados: %d",
                        modo, exploradosFinais
                    ));
                } else {
                    statusLabel.setText(String.format(
                        "%s | Alcançaram: %d/%d | Custo somado: %.1f | Nós explorados: %d",
                        modo, totalAlcancaram, totalInimigos, custoFinal, exploradosFinais
                    ));
                }
                timer.stop();
            }
        });
        timer.start();
    }
}