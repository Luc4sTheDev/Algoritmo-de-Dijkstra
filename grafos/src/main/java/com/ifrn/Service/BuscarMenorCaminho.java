package com.ifrn.Service;

import java.util.*;
import com.ifrn.Model.*;

public class BuscarMenorCaminho {

    private record NoFila(Vertices vertice, double fScore) {}

    public ResultadoBusca buscar(Grafo grafo, Vertices inicio, Vertices fim, double pesoHeuristica) {
        Map<Vertices, Double> gScore = new HashMap<>();
        Map<Vertices, Vertices> veioDe = new HashMap<>();
        Set<Vertices> visitados = new HashSet<>();
        List<Vertices> ordemExploracao = new ArrayList<>();

        PriorityQueue<NoFila> fila = new PriorityQueue<>(Comparator.comparingDouble(NoFila::fScore));

        gScore.put(inicio, 0.0);
        fila.add(new NoFila(inicio, pesoHeuristica * heuristica(inicio, fim)));

        while (!fila.isEmpty()) {
            Vertices atual = fila.poll().vertice();

            if (!visitados.add(atual)) continue;
            ordemExploracao.add(atual);

            if (atual.equals(fim)) {
                return new ResultadoBusca(reconstruirCaminho(veioDe, fim), ordemExploracao, gScore.get(fim));
            }

            for (Arestas aresta : grafo.getArestas(atual)) {
                Vertices vizinho = aresta.destino();
                double novoG = gScore.get(atual) + aresta.peso();

                if (novoG < gScore.getOrDefault(vizinho, Double.POSITIVE_INFINITY)) {
                    gScore.put(vizinho, novoG);
                    veioDe.put(vizinho, atual);
                    double f = novoG + (pesoHeuristica * heuristica(vizinho, fim));
                    fila.add(new NoFila(vizinho, f));
                }
            }
        }

        return new ResultadoBusca(List.of(), ordemExploracao, Double.POSITIVE_INFINITY);
    }

    //utiliza o algoritmo do A*
    private double heuristica(Vertices a, Vertices b) {
        return Math.abs(a.linha() - b.linha()) + Math.abs(a.coluna() - b.coluna());
    }

    private List<Vertices> reconstruirCaminho(Map<Vertices, Vertices> veioDe, Vertices fim) {
        LinkedList<Vertices> caminho = new LinkedList<>();
        for (Vertices atual = fim; atual != null; atual = veioDe.get(atual)) {
            caminho.addFirst(atual);
        }
        return caminho;
    }
}