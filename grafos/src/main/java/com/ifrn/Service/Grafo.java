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


   public void adicionarAresta(String origem, String destino, double peso){

   /* 
   Buscar o vertice, confirmar se ele existe se sim -> não entra no if, se não -> cria ele e após adiciona a ligação
      if () {
         
      }
   */

   
         Vertices inicio = new Vertices(origem);
         Vertices fim = new Vertices(destino);
         
         Arestas arestas = new Arestas(peso, inicio, fim);

         listAdjacencias.get(inicio).add(arestas);
      

   }

   public void removerVertice()	{

   }

   public void removerAresta(){

   }

   public void buscarVertice(){

   }

   public void buscarVizinhos(){

   }

   public void existeVertice(){

   }

   public void existeAresta()	{

   }

   public void imprimirGrafo(){

   }
   
   


    
}
