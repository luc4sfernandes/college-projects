# College Projects

Atividades da graduação em Análise e Desenvolvimento de Sistemas (ADS) — dos fundamentos em C à programação orientada a objetos em Java.

Projetos originais preservados e revisitados em Java, na ordem em que os conteúdos avançam. Cada pasta traz o `README.md` original do desafio.

## C

| Projeto | Conceitos |
| --- | --- |
| [Super Trunfo — Países](c/super-trunfo-paises/) | Entrada/saída, tipos e cálculos |
| [Xadrez](c/xadrez/) | Repetição, loops aninhados e recursão |
| [Batalha Naval](c/batalha-naval/) | Vetores e matrizes |
| [War](c/war/) | `struct`, ponteiros e memória dinâmica |
| [Free Fire](c/free-fire/) | Busca e ordenação |
| [Tetris Stack](c/tetris-stack/) | Fila circular e pilha |
| [Detective Quest](c/detective-quest/) | Árvore binária, BST e tabela hash |

## Java

| Projeto | Conceitos |
| --- | --- |
| [Os Guardiões de Eldoria](java/os-guardioes-de-eldoria/) | Classes e objetos |
| [Os Guardiões de Eldoria — A Saga Continua](java/os-guardioes-de-eldoria-a-saga-continua/) | Herança, encapsulamento e polimorfismo |
| [Caça ao Tesouro Paralela](java/caca-ao-tesouro-paralela/) | Threads e concorrência |
| [Super Trunfo — Persistência](java/super-trunfo-persistencia/) | JDBC |

_Arquivos Java preservados como entregues, em revisão._

## Executar

Na pasta do projeto:

**C**

```bash
gcc -std=gnu11 -Wall -Wextra -o programa <arquivo>.c
./programa
```

**Java**

```bash
javac *.java
java <ClassePrincipal>
```

> `super-trunfo-persistencia` exige o driver JDBC do Apache Derby no classpath. Detalhes no README da pasta.

---

Licença Apache 2.0 — ver [`LICENSE`](LICENSE).
