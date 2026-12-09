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

        int nLinhas = linhas.size();
        int nColunas = linhas.get(0).length;
        char[][] matriz = new char[nLinhas][nColunas];
        Grafo grafo = new Grafo();
        Vertices inicio = null, fim = null;

        for (int i = 0; i < nLinhas; i++) {
            for (int j = 0; j < nColunas; j++) {
                char c = linhas.get(i)[j].charAt(0);
                matriz[i][j] = c;
                if (c != '#') {
                    Vertices v = new Vertices(i, j);
                    grafo.adicionarVertice(v);
                    if (c == 'S') inicio = v;
                    if (c == 'E') fim = v;
                }
            }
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

        return new DadosMap(matriz, grafo, inicio, fim);
    }
}