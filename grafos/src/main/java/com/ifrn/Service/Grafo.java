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


   public void adicionarAresta(String origem, String destino, double peso) {

      if (peso <= 0) {
         System.out.println("ERRO: Peso invalido, não pode ser negativo, nem 0!!");
         return;
      }

      Vertices inicio = new Vertices(origem);
      Vertices fim = new Vertices(destino);

      listAdjacencias.putIfAbsent(inicio, new ArrayList<>());
      listAdjacencias.putIfAbsent(fim, new ArrayList<>());


      List<Arestas> arestas = listAdjacencias.get(inicio);

      for (Arestas aresta : arestas) {
         if (aresta.destino().equals(fim)) {
            System.out.println("Inválido: relação já existente!");
            return;
         }
      }

      Arestas novaAresta = new Arestas(peso, inicio, fim);
      arestas.add(novaAresta);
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
