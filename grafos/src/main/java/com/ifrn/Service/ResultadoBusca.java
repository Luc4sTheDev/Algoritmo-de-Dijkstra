package com.ifrn.Service;

import java.util.List;

import com.ifrn.Model.Arestas;
import com.ifrn.Model.Vertices;

public record ResultadoBusca(
      List<Vertices> caminho,
      List<Vertices> explorados,
      double custoTotal
) {}
