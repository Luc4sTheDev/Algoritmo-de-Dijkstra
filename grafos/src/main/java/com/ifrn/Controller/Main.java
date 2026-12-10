package com.ifrn.Controller;

import javax.swing.SwingUtilities;
import com.ifrn.Service.DadosMap;
import com.ifrn.Service.LerArquivos;
import com.ifrn.View.VisualizadorGrid;

public class Main {
    public static void main(String[] args) throws Exception {
        String caminho = "grafos/src/main/java/com/ifrn/ArquivosConfig/mapa02.txt";
        DadosMap mapa = new LerArquivos().lerMapa(caminho);
        SwingUtilities.invokeLater(() -> new VisualizadorGrid(mapa).setVisible(true));
    }
}