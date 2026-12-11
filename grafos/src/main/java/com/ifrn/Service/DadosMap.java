package com.ifrn.Service;

import java.util.List;
import com.ifrn.Model.Vertices;

public record DadosMap(
    char[][] matriz,
    Grafo grafo,
    List<Vertices> inicios,
    Vertices fim
) {}