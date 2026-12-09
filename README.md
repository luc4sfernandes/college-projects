<div align="center">

<h1>🎓 College Projects</h1>

<p>Desafios e projetos da graduação em <strong>Análise e Desenvolvimento de Sistemas</strong>, organizados por semestre e disciplina.</p>

<p>
  <img alt="C" src="https://img.shields.io/badge/C-00599C?style=for-the-badge&logo=c&logoColor=white">
  <img alt="Java" src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white">
  <img alt="ADS" src="https://img.shields.io/badge/ADS-Gradua%C3%A7%C3%A3o-6f42c1?style=for-the-badge">
  <img alt="Licença" src="https://img.shields.io/badge/Licen%C3%A7a-Apache%202.0-blue?style=for-the-badge">
</p>

</div>

---

## 📖 Sobre

Repositório com os desafios práticos do curso, organizados por semestre e disciplina.

- **C**: fundamentos de programação e estruturas de dados.
- **Java**: orientação a objetos, concorrência e persistência.

> Os projetos em C foram preservados como entregues. Os projetos em Java estão em revisão.

> ✅ = desafio concluído.

## 🗓️ 1º semestre

### Introdução à Programação de Computadores

| Desafio | Prazo | Status | Conceitos |
| --- | :---: | :---: | --- |
| [Cartas Super Trunfo](1-semestre/introducao-a-programacao-de-computadores/super-trunfo/) | 17/06/2025 | ✅ | Entrada/saída, tipos e cálculos |
| [Lógica Super Trunfo](1-semestre/introducao-a-programacao-de-computadores/super-trunfo/) | 17/06/2025 | ✅ | Decisões, menus e comparações |
| [Xadrez](1-semestre/introducao-a-programacao-de-computadores/xadrez/) | 17/06/2025 | ✅ | Repetição, loops aninhados e recursão |
| [Batalha Naval](1-semestre/introducao-a-programacao-de-computadores/batalha-naval/) | 17/06/2025 | ✅ | Vetores e matrizes |

> Os dois desafios de Super Trunfo usam o mesmo programa, que integra cadastro, cálculos e lógica de comparação.

## 🗂️ 2º semestre

### Estrutura de Dados

| Desafio | Prazo | Status | Conceitos |
| --- | :---: | :---: | --- |
| [War Estruturado - Tema 1](2-semestre/estrutura-de-dados/war-estruturado/) | 01/12/2025 | ✅ | `struct`, vetores e menus |
| [Free Fire - Tema 2](2-semestre/estrutura-de-dados/free-fire/) | 01/12/2025 | ✅ | `struct`, lista encadeada, busca e ordenação |
| [Tetris Stack - Tema 3](2-semestre/estrutura-de-dados/tetris-stack/) | 01/12/2025 | ✅ | Fila circular e pilha |
| [Detective Quest - Tema 4](2-semestre/estrutura-de-dados/detective-quest/) | 01/12/2025 | ✅ | Árvore binária, BST e tabela hash |

## ☕ 4º semestre

### Programação Orientada a Objetos em Java

| Projeto | Conceitos |
| --- | --- |
| [Os Guardiões de Eldoria](4-semestre/programacao-orientada-a-objetos-em-java/os-guardioes-de-eldoria/) | Classes, objetos e encapsulamento |
| [Os Guardiões de Eldoria - A Saga Continua](4-semestre/programacao-orientada-a-objetos-em-java/os-guardioes-de-eldoria-a-saga-continua/) | Herança, polimorfismo e sobrescrita |
| [Caça ao Tesouro Paralela](4-semestre/programacao-orientada-a-objetos-em-java/caca-ao-tesouro-paralela/) | Threads, concorrência e exceções |
| [Super Trunfo - Persistência](4-semestre/programacao-orientada-a-objetos-em-java/super-trunfo-persistencia/) | JDBC, CRUD e Apache Derby |

## 📁 Estrutura

```text
college-projects/
├── 1-semestre/
│   └── introducao-a-programacao-de-computadores/
│       ├── super-trunfo/
│       ├── xadrez/
│       └── batalha-naval/
├── 2-semestre/
│   └── estrutura-de-dados/
│       ├── war-estruturado/
│       ├── free-fire/
│       ├── tetris-stack/
│       └── detective-quest/
└── 4-semestre/
    └── programacao-orientada-a-objetos-em-java/
        ├── os-guardioes-de-eldoria/
        ├── os-guardioes-de-eldoria-a-saga-continua/
        ├── caca-ao-tesouro-paralela/
        └── super-trunfo-persistencia/
```

## ▶️ Como executar

Cada pasta mantém o `README.md` original do desafio, com instruções específicas.

### C

```bash
gcc -std=gnu11 -Wall -Wextra -o programa <arquivo>.c
./programa
```

### Java

```bash
javac *.java
java <ClassePrincipal>
```

> `super-trunfo-persistencia` exige o driver JDBC do Apache Derby no classpath. Detalhes no README da pasta.

## 📄 Licença

Distribuído sob a licença [Apache 2.0](LICENSE).
