package com.ifrn.Service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LerArquivos {

     public Grafo lerGrafo(String caminho) {

        Grafo grafo = new Grafo();

        try (BufferedReader br = new BufferedReader(new FileReader(caminho))) {

            String linha;

            br.readLine();

            while ((linha = br.readLine()) != null) {

                if (linha.isBlank()) {
                    continue;
                }

                String[] dados = linha.split(",");

                if (dados.length != 3) {
                    System.out.println("ERRO: Linha inválida: " + linha);
                    continue;
                }

                try {
                    String origem = dados[0].trim();
                    String destino = dados[1].trim();
                    double peso = Double.parseDouble(dados[2].trim());

                    grafo.adicionarAresta(origem, destino, peso);

                } catch (NumberFormatException e) {
                    System.out.println("ERRO: Peso inválido na linha: " + linha);
                }
            }

        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo: " + e.getMessage());
        }

        return grafo;
    
    }
}
