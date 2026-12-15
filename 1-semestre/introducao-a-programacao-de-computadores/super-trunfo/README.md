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
- [Observações e limitações atuais](#observações-e-limitações-atuais)

## Estrutura do projeto

```
super-trunfo/
├── README.md                  # Este arquivo
├── main/                      # Implementação em Java
│   ├── Main.java              # Entrada de dados e fluxo principal
│   ├── Carta.java             # Dados de uma carta e cálculos
│   ├── Comparacao.java        # Comparações entre cartas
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
javac -cp lib/commons-collections4-4.6.0.jar Main.java Carta.java Comparacao.java
java -cp .:lib/commons-collections4-4.6.0.jar Main
```

No Windows, separe os caminhos do classpath com `;`:

```bat
javac -cp lib\commons-collections4-4.6.0.jar Main.java Carta.java Comparacao.java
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
Área: 65,00

...

Venceu PIB per Capita - Carta 2
PIB per Capita: 7,67
```

A ordem das comparações é: população, área, PIB, pontos turísticos, densidade demográfica e PIB per capita.

## Classes

### `Carta`

Armazena os dados de uma carta e faz os cálculos:

- `cadastroCarta()`: lê os dados pelo terminal.
- `imprimir()`: mostra os dados e os valores calculados.
- `densidadePopulacional()`: população dividida pela área.
- `perCapita()`: PIB dividido pela população.
- `superPoder()`: soma dos atributos e dos valores calculados. O método existe, mas não é chamado pelo fluxo atual.

### `Comparacao`

Compara cartas vizinhas na lista (`i` com `i + 1`) e guarda o resultado no `LinkedMap`. Cada atributo tem um método próprio: `comparacaoPopulacao()`, `comparacaoArea()`, `comparacaoPib()`, `comparacaoPontosTuristicos()`, `comparacaoDensidadePopulacional()` e `comparacaoPibPercapita()`.

### `Main`

Lê a quantidade de cartas, cria os objetos, chama o cadastro, imprime as cartas e executa as comparações na ordem definida.

## Observações e limitações atuais

- As comparações são feitas apenas entre cartas vizinhas, não entre todos os pares.
- Empates não são tratados; os comentários `Não feito tratamento caso empate!!!` marcam esses pontos.
- A impressão das comparações usa índices fixos (`mapa.get(0)` a `mapa.get(5)`). Se houver empate, as chaves podem mudar de posição.
- Para densidade demográfica, o código atual considera vencedora a carta com o **maior** valor. No enunciado original, vence a carta com o **menor** valor.
- O programa não valida quantidade menor que 2 cartas; nesse caso a execução pode falhar.
- Área e PIB são exibidos com 6 casas decimais no cadastro e com 2 casas nas comparações.
