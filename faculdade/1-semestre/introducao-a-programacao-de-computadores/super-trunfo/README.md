# Super Trunfo - Países (Java)

> Implementação em Java do cadastro e da comparação de cartas do jogo Super Trunfo.

Este projeto recria, em Java, o desafio Super Trunfo - Países. O enunciado original e a versão em C ficam em [`Original/`](Original/), referenciada neste documento como **Código original do projeto**.

## Funcionalidades

- Cadastro interativo de duas ou mais cartas de cidades.
- Cálculo de densidade populacional e PIB per capita.
- Comparação de população, área, PIB, pontos turísticos, densidade demográfica e PIB per capita.
- Exibição da carta vencedora em cada comparação.

## Sumário

- [Estrutura do projeto](#estrutura-do-projeto)
- [Requisitos](#requisitos)
- [Biblioteca usada](#biblioteca-usada)
- [Como compilar e executar](#como-compilar-e-executar)
- [Como usar](#como-usar)
- [Classes](#classes)
- [Dívida técnica e refatoração futura](#dívida-técnica-e-refatoração-futura)

## Estrutura do projeto

```
super-trunfo/
├── README.md                  # Este arquivo
├── main/                      # Implementação em Java
│   ├── Main.java              # Entrada de dados e fluxo principal
│   ├── Carta.java             # Dados de uma carta e cálculos
│   ├── ComparacaoCartas.java  # Comparações entre cartas
│   ├── lib/
│   │   └── commons-collections4-4.6.0.jar
│   └── .vscode/settings.json  # Classpath do jar no VS Code/VSCodium
└── Original/                  # Código original do projeto
    ├── README.md              # Enunciado original do desafio
    ├── CartasSuperTrunfo.c    # Implementação original em C
    └── executavel             # Executável da versão em C
```

## Requisitos

- JDK 8 ou superior (testado com OpenJDK 25).
- Apache Commons Collections 4.6.0, já incluído em `main/lib/`.
- Não é necessário Maven ou Gradle.

## Biblioteca usada

O projeto usa a classe `LinkedMap` da biblioteca **Apache Commons Collections**:

- Coordenadas Maven: `org.apache.commons:commons-collections4:4.6.0`
- Arquivo local: `main/lib/commons-collections4-4.6.0.jar`
- Página do projeto: <https://commons.apache.org/proper/commons-collections/>
- Download: <https://repo.maven.apache.org/maven2/org/apache/commons/commons-collections4/4.6.0/>

O `LinkedMap` mantém a ordem de inserção e permite acessar chave e valor por índice, sem converter o mapa para lista:

```java
import org.apache.commons.collections4.map.LinkedMap;

LinkedMap<String, Object> mapa = new LinkedMap<>();
mapa.put("Teclado", 150.00);
mapa.put("Mouse", 80.50);

String chave = mapa.get(0);      // "Teclado"
Object valor = mapa.getValue(0); // 150.0
```

No projeto, o tipo usado é `LinkedMap<String, Object>` porque o mapa guarda `Integer`, `Double` e `null`.

### Classpath no VS Code/VSCodium

O arquivo `main/.vscode/settings.json` adiciona o jar ao classpath:

```json
{
    "java.project.referencedLibraries": [
        "lib/**/*.jar"
    ]
}
```

Se o editor continuar acusando erro de pacote inexistente, execute `Java: Clean Java Language Server Workspace` na paleta de comandos e reinicie o editor.

Se o workspace aberto for a pasta `college-projects`, a configuração equivalente fica no `.vscode/settings.json` da raiz, com o glob `**/lib/**/*.jar`.

## Como compilar e executar

No terminal, entre na pasta `main`:

```bash
cd main
javac -cp lib/commons-collections4-4.6.0.jar Main.java Carta.java ComparacaoCartas.java
java -cp .:lib/commons-collections4-4.6.0.jar Main
```

No Windows, separe os caminhos do classpath com `;`:

```bat
javac -cp lib\commons-collections4-4.6.0.jar Main.java Carta.java ComparacaoCartas.java
java -cp .;lib\commons-collections4-4.6.0.jar Main
```

Para executar dentro do VS Code/VSCodium, abra `Main.java` e use o botão **Run** ou a configuração de execução com o classpath acima.

## Como usar

1. Informe quantas cartas deseja criar (use pelo menos 2).
2. Para cada carta, informe:
   - uma letra de `A` a `H`;
   - o código do estado com dois dígitos, de `01` a `04` (ex.: `A01`);
   - o nome da cidade;
   - a população (inteiro);
   - a área (decimal);
   - o PIB (decimal);
   - o número de pontos turísticos (inteiro).
3. O programa imprime os dados de cada carta.
4. Em seguida, imprime o vencedor de cada comparação.

Exemplo de saída (duas cartas):

```
// Carta 1 //
Letra: A
Código: 01
Cidade: A
População: 2
Área: 65,000000
PIB: 9,000000
Pontos Turísticos: 54
Densidade Populacional: 0,03
PIB per Capita: 4,50

// Carta 2 //
...
PIB per Capita: 7,67

Venceu População - Carta 2
População: 3

Venceu Área - Carta 1
Área: 65,000000

...

Venceu PIB per Capita - Carta 2
PIB per Capita: 7,67
```

A ordem das comparações é: população, área, PIB, pontos turísticos, densidade demográfica e PIB per capita. Para densidade demográfica, vence a carta com o menor valor; nos demais atributos, vence a carta com o maior valor.

## Classes

### `Carta`

Armazena os dados de uma carta e faz os cálculos:

- `cadastroCarta()`: lê os dados pelo terminal.
- `lerTexto(...)` (privado): imprime a pergunta e lê uma linha.
- `imprimir()`: mostra os dados e os valores calculados.
- `densidadePopulacional()`: população dividida pela área.
- `perCapita()`: PIB dividido pela população.
- `superPoder()`: soma dos atributos e dos valores calculados. O método existe, mas não é chamado pelo fluxo atual.

### `ComparacaoCartas`

Compara cartas vizinhas na lista (`i` com `i + 1`) e guarda o resultado no `LinkedMap`. O método privado `comparar(...)` centraliza o laço, a extração de cada valor (via lambda ou referência de método) e o sentido da comparação (`maiorVence`). Cada atributo tem um método público que chama `comparar(...)` e imprime o resultado: `populacao()`, `area()`, `pib()`, `pontosTuristicos()`, `densidadePopulacional()` e `pibPercapita()`.

A classe preserva o comportamento original, mas ainda tem pendências de empate e uso de índices fixos. Veja [Dívida técnica e refatoração futura](#dívida-técnica-e-refatoração-futura).

### `Main`

Lê a quantidade de cartas, cria os objetos, chama o cadastro, imprime as cartas e executa as comparações na ordem definida.

## Dívida técnica e refatoração futura

As refatorações recentes removeram a repetição do laço de comparação (`ComparacaoCartas.comparar(...)`) e do bloco de pergunta/leitura no cadastro (`Carta.lerTexto(...)`), preservando o comportamento existente. Ainda restam estes pontos:

- **Empates não tratados:** quando os valores são iguais, `comparar(...)` não grava resultado. Com índices fixos na impressão, um empate pode deslocar as chaves e gerar exceção ou valor incorreto.

- **Comparação apenas entre cartas vizinhas:** o laço compara `i` com `i + 1`, não todos os pares. Com 3 ou mais cartas, um mesmo atributo pode inserir mais de uma chave e quebrar os índices fixos usados na impressão.

- **Impressão acoplada à ordem de inserção:** os métodos usam `resultadosPorAtributo.get(0)` até `get(5)` e `getValue(0)` até `getValue(5)`. O ideal é guardar o vencedor e o valor por atributo, sem depender da posição no mapa.

- **Validação de entrada limitada:** o programa não valida quantidade menor que 2 cartas; nesse caso a execução pode falhar.

- **Próximos passos:** tratar empate em `comparar(...)`, registrar o resultado de cada atributo de forma explícita e remover os índices fixos da impressão.
