# Algoritmo de Dijkstra

Trabalho de Estrutura de Dados Não Lineares (TADS, IFRN Campus Nova Cruz).
Autores: Bruniely Campos e Lucas Gabriel de Lima.

## Problema

Pathfinding de inimigos (NPCs) em um mapa de jogo: encontrar o caminho de menor custo da origem até o alvo, desviando de obstáculos e de terrenos mais difíceis. O programa executa o Dijkstra e também uma versão com a heurística A*, para comparar o número de células exploradas.

## Requisitos

JDK 16 ou superior.

## Compilar

Na pasta que contém a pasta `grafos`:

```
javac -encoding UTF-8 -d out grafos/src/main/java/com/ifrn/Controller/*.java grafos/src/main/java/com/ifrn/Model/*.java grafos/src/main/java/com/ifrn/Service/*.java grafos/src/main/java/com/ifrn/View/*.java
```

## Executar

```
java -cp out com.ifrn.Controller.Main
```

Abre com `mapa02.txt`. Para usar outro mapa, clique em "Carregar Mapa" e escolha o arquivo .txt.

## Botões

- Buscar caminho: Dijkstra.
- Ativar A*: Dijkstra com heurística A*.
- Limpar: apaga a busca da tela.
- Carregar Mapa: abre outro arquivo de mapa.

## Criar um mapa

Arquivo .txt, um símbolo por célula, separados por espaço, todas as linhas com o mesmo tamanho. Salve em `grafos/src/main/java/com/ifrn/ArquivosConfig/`.

- `S`: origem (pode haver mais de uma)
- `E`: destino (apenas um)
- `.`: chão (custo 1)
- `~`: lama (custo 5)
- `#`: obstáculo

(coloque aqui o seu mapa de exemplo)

## Modelagem

- Vértice: cada célula que não é obstáculo.
- Aresta: ligação com a célula vizinha (cima, baixo, esquerda, direita).
- Peso: custo de entrar na célula de destino.
- Estrutura: grafo direcionado em lista de adjacência.

## Limitações

- Sem movimento na diagonal.
- Custos dos terrenos fixos no código.
