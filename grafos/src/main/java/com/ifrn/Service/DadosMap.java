package com.ifrn.Service;

import com.ifrn.Model.Arestas;
import com.ifrn.Model.Vertices;

public record DadosMap(
    char[][] matriz,
    Grafo grafo,
    Vertices inicio,
    Vertices fim
) {}
