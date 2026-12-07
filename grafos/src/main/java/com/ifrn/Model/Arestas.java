package com.ifrn.Model;

public class Arestas {

    private double peso;
    private Vertices origem;
    private Vertices destino;

    


    public Arestas(double peso, Vertices origem, Vertices destino) {
        this.peso = peso;
        this.origem = origem;
        this.destino = destino;
    }


    public Arestas() {
    }


    public Vertices getOrigem() {
        return this.origem;
    }

    public void setOrigem(Vertices origem) {
        this.origem = origem;
    }

    public Vertices getDestino() {
        return destino;
    }

    public void setDestino(Vertices destino) {
        this.destino = destino;
    }
   
    
    public double getPeso() {
        return this.peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

}
