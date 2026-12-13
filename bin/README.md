# Sistema de Gerenciamento de Campeonato de e-Sports (eSports Manager)

Trabalho acadêmico de **Estrutura de Dados (ED)** desenvolvido para fins de estudo e avaliação técnica.

O sistema implementa manualmente todas as estruturas de dados sem a utilização de Java Collections (`ArrayList`, `LinkedList`, `HashMap`, `Queue`, `Stack`).

---

## 📁 Arquitetura do Projeto

A estrutura de diretórios segue o padrão Maven e acadêmico:

```text
esports-manager-main/
├── data/                       # Arquivos de dados e persistência
├── docs/                       # Documentação técnica e relatórios acadêmicos
├── src/
│   └── main/
│       └── java/
│           └── br/edu/ifba/esports/
│               ├── app/        # Ponto de entrada (MainApp)
│               ├── datastructures/ # Estruturas customizadas (Lista, Pilha, Fila, Nó)
│               ├── model/      # Classes de domínio (Jogador, Equipe, Estatística)
│               └── service/    # Regras de negócio e algoritmos (MergeSort, Busca)
├── pom.xml                     # Arquivo de configuração Maven
├── .gitignore                  # Arquivos ignorados pelo Git
└── README.md                   # Documentação do projeto
```

---

## 🛠️ Estruturas de Dados Customizadas

1. **`ListaEncadeada<T>`**: Lista duplamente encadeada dinâmica para armazenamento de Equipes e Jogadores.
2. **`PilhaEncadeada<T>`**: Pilha LIFO para registro e consulta de Histórico de Alterações.
3. **`FilaEncadeada<T>`**: Fila FIFO para gerenciamento dos Jogadores Reservas da equipe.
4. **`MergeSort`**: Algoritmo de ordenação \(O(n \log n)\) para listagem por estatísticas.

---

## 🚀 Como Executar

### Utilizando Maven:
```bash
mvn clean package
java -jar target/esports-manager-1.0-SNAPSHOT.jar
```

### Compilação Direta no Terminal (sem Maven):
```bash
mkdir -p bin
javac -d bin src/main/java/br/edu/ifba/esports/*/*.java src/main/java/br/edu/ifba/esports/*/*/*.java
java -cp bin br.edu.ifba.esports.app.MainApp
```
