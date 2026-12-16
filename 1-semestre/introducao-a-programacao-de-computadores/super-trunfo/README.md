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

A ordem das comparações é: população, área, PIB, pontos turísticos, densidade demográfica e PIB per capita. Para densidade demográfica, vence a carta com o menor valor; nos demais atributos, vence a carta com o maior valor.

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

A classe funciona e cobre quase todo o comportamento pedido no README do `Original/`, mas tem problemas estruturais que pedem refatoração futura. Veja [Dívida técnica e refatoração futura](#dívida-técnica-e-refatoração-futura).

### `Main`

Lê a quantidade de cartas, cria os objetos, chama o cadastro, imprime as cartas e executa as comparações na ordem definida.

## Dívida técnica e refatoração futura

A classe `Comparacao` funciona e cobre quase todo o comportamento pedido no README do `Original/` (**Código original do projeto**). Mesmo assim, precisa de refatoração futura por causa de problemas de estrutura e manutenção:

- **Baixa legibilidade:** os seis métodos são quase iguais e repetem o mesmo laço, os mesmos `if` e o mesmo padrão de `mapa.put(...)`. O objetivo de cada método só aparece no nome e nas strings das chaves.
- **Repetição e volume desnecessário de código:** a mesma lógica de comparação está duplicada seis vezes. Alterar uma regra exige editar todos os métodos e aumenta a chance de esquecer um deles.
- **Manutenção difícil:** a lógica de comparação está misturada com a gravação no `LinkedMap` e com a impressão da saída. Corrigir ou ampliar um atributo pode afetar os outros.
- **Pouca extensibilidade:** tarefas simples como adicionar tratamento de empate ou avaliar mais de 2 cartas que não sejam vizinhas exigem refatorar a classe, não apenas um ajuste pequeno. Os índices fixos usados na impressão (`mapa.get(0)` a `mapa.get(5)`) também dependem da ordem exata das inserções.
- **Refatoração sugerida:** centralizar a comparação em um método reutilizável, registrar o resultado de cada atributo de forma explícita, tratar empates no mesmo ponto e separar a lógica de comparação da impressão. Depois, avaliar todos os pares de cartas (ou apenas duas, conforme o escopo) fica direto.

### Pendências e limitações atuais

- As comparações são feitas apenas entre cartas vizinhas, não entre todos os pares.
- Empates não são tratados; os comentários `Não feito tratamento caso empate!!!` marcam esses pontos.
- A impressão das comparações usa índices fixos (`mapa.get(0)` a `mapa.get(5)`). Se houver empate, as chaves podem mudar de posição.
- O programa não valida quantidade menor que 2 cartas; nesse caso a execução pode falhar.
- Área e PIB são exibidos com 2 casas decimais nas comparações. No cadastro, o código atual ainda usa `%f`, que mostra 6 casas.
