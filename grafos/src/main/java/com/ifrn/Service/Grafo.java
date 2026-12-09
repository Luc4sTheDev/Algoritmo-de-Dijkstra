package com.ifrn.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.ifrn.Model.Arestas;
import com.ifrn.Model.Vertices;

public class Grafo {

   private Map<Vertices, List<Arestas>> listAdjacencias = new HashMap<>();

   public void adicionarVertice(Vertices nomeVertice){
   
      listAdjacencias.putIfAbsent(nomeVertice, new ArrayList<>());

   }


  public void adicionarAresta(Vertices origem, Vertices destino, double peso) {
    if (peso <= 0) {
        System.out.println("ERRO: Peso invalido, não pode ser negativo, nem 0!!");
        return;
    }

    listAdjacencias.putIfAbsent(origem, new ArrayList<>());
    listAdjacencias.putIfAbsent(destino, new ArrayList<>());

    List<Arestas> arestas = listAdjacencias.get(origem);

    for (Arestas aresta : arestas) {
        if (aresta.destino().equals(destino)) {
            System.out.println("Inválido: relação já existente!");
            return;
        }
    }

    arestas.add(new Arestas(peso, origem, destino));
   }
   
   public Vertices buscarVertice(Vertices vertice){

      for (Map.Entry<Vertices, List<Arestas>> auxi : listAdjacencias.entrySet()) {
         if (auxi.getKey().equals(vertice)) {
            return auxi.getKey();
         }
      }
      return null;
   }
   
   public List<Vertices> buscarVizinhos(Vertices vertice){
      
      List<Vertices> vizinhos = new ArrayList<>();

      for (Map.Entry<Vertices, List<Arestas>> auxi : listAdjacencias.entrySet()) {
         if (auxi.getKey().equals(vertice)) {
            for (Arestas arestas : auxi.getValue()) {
               vizinhos.add(arestas.destino());         
            }
         }
      }

      return vizinhos;
   }
   /* NÂO SEI SE PRECISA:

   public void removerVertice(){

   }

   public void removerAresta(){

   }
   */

   public List<Arestas> getArestas(Vertices vertice) {
    return listAdjacencias.getOrDefault(vertice, List.of());
   }
  
   public boolean existeAresta(Arestas arestas){

      for (Map.Entry<Vertices, List<Arestas>> list: listAdjacencias.entrySet()) {
         if (list.getValue().contains(arestas)) {
            return true;
         }
      }

      return false;
      
   }

   public void imprimirGrafo(){
      if (listAdjacencias.isEmpty()) {
         System.out.println("O grafo está vazio no momento!");
         return;
      }
      for (Map.Entry<Vertices, List<Arestas>> list: listAdjacencias.entrySet()) {
         System.out.println("Vertice: " + list.getKey() + " -> Aresta: " + list.getValue());
      }
   }

    
}
