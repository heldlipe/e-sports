# Arquitetura e Modelagem do Sistema eSports Manager

## 1. Módulos e Pacotes

- `br.edu.ifba.esports.datastructures`: Contém os componentes genéricos base para estruturas encadeadas.
- `br.edu.ifba.esports.model`: Contém as classes que mapeiam o domínio da aplicação.
- `br.edu.ifba.esports.service`: Contém as regras do campeonato, algoritmos de busca e ordenação.
- `br.edu.ifba.esports.app`: Contém a classe inicializadora do console.

## 2. Requisitos Funcionais vs Estruturas Utilizadas

| Requisito | Estrutura / Algoritmo | Complexidade |
|-----------|------------------------|--------------|
| Histórico de alterações | `PilhaEncadeada<T>` | \(O(1)\) Inserção / Consulta |
| Fila de Reservas | `FilaEncadeada<T>` | \(O(1)\) Enfileirar / Desenfileirar |
| Lista de Equipes e Jogadores | `ListaEncadeada<T>` | \(O(1)\) Adicionar, \(O(n)\) Buscar |
| Ranking por Estatística | `MergeSort` | \(O(n \log n)\) |
