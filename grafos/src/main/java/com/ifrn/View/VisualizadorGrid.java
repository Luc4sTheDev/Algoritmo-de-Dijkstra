package com.ifrn.View;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.util.HashSet;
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
    private final int tamanhoCelula = 35;
    private Timer timer;

    public VisualizadorGrid(DadosMap mapa) {
        this.mapa = mapa;
        setTitle("PathFinding exemplo usando Djkistra");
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

                        //Aqui qualquer parte do mapa identificado como # vai ser colocado como cubo preto
                        if (c == '#') {
                            g.setColor(Color.BLACK);
                        } 
                        else if (v.equals(VisualizadorGrid.this.mapa.inicio())) {
                            g.setColor(Color.RED);
                        } 
                        else if (v.equals(VisualizadorGrid.this.mapa.fim())) {
                            g.setColor(Color.GREEN);
                        } 
                        else if (caminhoFinal.contains(v)) {
                            g.setColor(Color.YELLOW);
                        } 
                        else if (exploradosVisiveis.contains(v)) {
                            g.setColor(new Color(135, 206, 250));
                        } 
                        else if (c == '~') {
                            g.setColor(new Color(190, 170, 140));
                        } 
                        else {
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
        JButton btnLimpar = new JButton("Limpar");
        JButton btnCarregar = new JButton("Carregar Mapa");

         btnBuscar.addActionListener(e -> executar());
         btnLimpar.addActionListener(e -> limpar());
         btnCarregar.addActionListener(e -> carregarNovoMapa());

        JPanel topo = new JPanel();
        topo.add(btnBuscar);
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

    private void executar() {
            if (timer != null) timer.stop();
            exploradosVisiveis.clear();
            caminhoFinal.clear();

            ResultadoBusca res = buscador.buscar(mapa.grafo(), mapa.inicio(), mapa.fim(), 1.0);

            final int[] idx = {0};
            timer = new Timer(25, e -> {
                if (idx[0] < res.explorados().size()) {
                    exploradosVisiveis.add(res.explorados().get(idx[0]++));
                    painelGrid.repaint();
                } else {
                    caminhoFinal.addAll(res.caminho());
                    painelGrid.repaint();
                    if (res.caminho().isEmpty()) {
                        statusLabel.setText("Caminho não encontrado | Nós explorados: " + res.explorados().size());
                    } else {
                        statusLabel.setText(String.format(
                            "Custo total: %.1f | Nós explorados: %d",
                            res.custoTotal(), res.explorados().size()
                        ));
                    }
                    timer.stop();
                }
            });
            timer.start();
    }
}