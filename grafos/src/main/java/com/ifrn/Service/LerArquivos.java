package com.ifrn.Service;

import java.io.*;
import java.util.*;
import com.ifrn.Model.*;

public class LerArquivos {

    public DadosMap lerMapa(String caminho) throws IOException {
        List<String[]> linhas = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(caminho))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                if (!linha.isBlank()) {
                    linhas.add(linha.trim().split("\\s+"));
                }
            }
        }

        if (linhas.isEmpty()) {
            throw new IOException("O arquivo de mapa está vazio.");
        }

        int nLinhas = linhas.size();
        int nColunas = linhas.get(0).length;

        for (String[] l : linhas) {
            if (l.length != nColunas) {
                throw new IOException("As linhas do mapa estão com tamanhos diferentes.");
            }
        }

        char[][] matriz = new char[nLinhas][nColunas];
        Grafo grafo = new Grafo();
        List<Vertices> inicios = new ArrayList<>();
        Vertices fim = null;

        for (int i = 0; i < nLinhas; i++) {
            for (int j = 0; j < nColunas; j++) {
                char c = linhas.get(i)[j].charAt(0);
                matriz[i][j] = c;
                if (c != '#') {
                    Vertices v = new Vertices(i, j);
                    grafo.adicionarVertice(v);
                    if (c == 'S') inicios.add(v);
                    if (c == 'E') fim = v;
                }
            }
        }

        if (inicios.isEmpty() || fim == null) {
            throw new IOException("O mapa precisa de pelo menos uma origem (S) e um destino (E).");
        }

        int[][] direcoes = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        for (int i = 0; i < nLinhas; i++) {
            for (int j = 0; j < nColunas; j++) {
                if (matriz[i][j] == '#') continue;
                Vertices atual = new Vertices(i, j);

                for (int[] d : direcoes) {
                    int ni = i + d[0], nj = j + d[1];
                    if (ni >= 0 && ni < nLinhas && nj >= 0 && nj < nColunas && matriz[ni][nj] != '#') {
                        double peso = (matriz[ni][nj] == '~') ? 5.0 : 1.0;
                        grafo.adicionarAresta(atual, new Vertices(ni, nj), peso);
                    }
                }
            }
        }

        return new DadosMap(matriz, grafo, inicios, fim);
    }
}