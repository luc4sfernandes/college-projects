# Xadrez (Java)

> Implementação em Java de uma partida de xadrez no terminal com a biblioteca chesslib.

Este projeto recria, em Java, o desafio Xadrez - MateCheck. O enunciado original e a versão em C ficam em [`Original/`](Original/), referenciada neste documento como **Código original do projeto**. A versão em C simula a movimentação das peças com menus, loops e recursão; esta versão em Java troca o simulador por uma partida real, com tabuleiro, leitura de lances e uso da biblioteca chesslib.

## Funcionalidades

- Tabuleiro na posição inicial do xadrez.
- Impressão do tabuleiro em ASCII a cada lance.
- Leitura de lances em notação de coordenadas (ex.: `e2e4`).
- Verificação do lance com `Board.isMoveLegal(...)` e execução com `Board.doMove(...)`.
- Exibição da mensagem `Movimento Invalido` quando o lance é recusado.
- Verificação de xeque-mate e empate com `Board.isMated()` e `Board.isDraw()`.

## Sumário

- [Estrutura do projeto](#estrutura-do-projeto)
- [Requisitos](#requisitos)
- [Bibliotecas usadas](#bibliotecas-usadas)
- [Como compilar e executar](#como-compilar-e-executar)
- [Como usar](#como-usar)
- [Classes](#classes)
- [Dívida técnica e refatoração futura](#dívida-técnica-e-refatoração-futura)

## Estrutura do projeto

```
xadrez/
├── README.md                    # Este arquivo
├── main/
│   └── Main.java                # Tabuleiro, leitura e validação dos lances
├── bin/
│   └── Main.class               # Classe compilada (saída do javac)
├── lib/
│   ├── chesslib-1.3.7.jar       # Tabuleiro e regras de xadrez
│   └── commons-lang3-3.18.0.jar # Dependência da chesslib
├── .vscode/
│   └── settings.json            # Pastas de código, saída e jars no VS Code
├── referencia/
│   └── anatomia-de-um-motor-de-xadrez.pdf
└── Original/                    # Código original do projeto
    ├── README.md                # Enunciado original do desafio
    ├── xadrez.c                 # Implementação original em C
    └── executavel               # Executável da versão em C
```

## Requisitos

- JDK 11 ou superior (testado com OpenJDK 25).
- chesslib 1.3.7 e Apache Commons Lang 3.18.0, já incluídos em `lib/`.
- Não é necessário Maven ou Gradle.

## Bibliotecas usadas

### chesslib

A biblioteca cuida do tabuleiro, dos lances e das regras de xadrez:

- Coordenadas Maven: `com.github.bhlangonijr:chesslib:1.3.7`
- Arquivo local: `lib/chesslib-1.3.7.jar`
- Página do projeto: <https://github.com/bhlangonijr/chesslib>
- Download: <https://jitpack.io/com/github/bhlangonijr/chesslib/1.3.7/>

Uso no projeto:

```java
import com.github.bhlangonijr.chesslib.Board;
import com.github.bhlangonijr.chesslib.move.Move;

Board board = new Board(); // posição inicial; brancas jogam
Move lance = new Move("e2e4", board.getSideToMove());

if (board.isMoveLegal(lance, true)) {
    board.doMove(lance);
}
```

- `Board` guarda a posição, o lado que joga, direitos de roque, en passant e histórico.
- `board.toString()` devolve o tabuleiro visto pelas brancas e a linha `Side: WHITE` ou `Side: BLACK`.
- `Move(String, Side)` lê a origem e o destino em coordenadas (ex.: `e2e4`) e aceita a peça de promoção como quinto caractere (ex.: `a7a8q`).
- `board.isMoveLegal(lance, true)` faz a validação completa de configuração: peça na origem, lado correto, captura de peça amiga, promoção, roque e segurança do rei.
- `board.isMated()` e `board.isDraw()` consultam o estado da partida.

### Apache Commons Lang

A chesslib depende desta biblioteca internamente:

- Coordenadas Maven: `org.apache.commons:commons-lang3:3.18.0`
- Arquivo local: `lib/commons-lang3-3.18.0.jar`
- Página do projeto: <https://commons.apache.org/proper/commons-lang/>
- Download: <https://repo.maven.apache.org/maven2/org/apache/commons/commons-lang3/3.18.0/>

Os dois jars precisam estar no classpath. Sem o `commons-lang3`, a chesslib não carrega.

### Classpath no VS Code/VSCodium

O arquivo `.vscode/settings.json` na raiz da pasta `xadrez` configura código-fonte, saída e bibliotecas:

```json
{
    "java.project.sourcePaths": ["main"],
    "java.project.outputPath": "bin",
    "java.project.referencedLibraries": ["lib/**/*.jar"]
}
```

Se o workspace aberto for a pasta `college-projects`, a configuração equivalente fica no `.vscode/settings.json` da raiz, com o glob `**/lib/**/*.jar`.

Se o editor continuar acusando erro de pacote inexistente, execute `Java: Clean Java Language Server Workspace` na paleta de comandos e reinicie o editor.

## Como compilar e executar

No terminal, na raiz da pasta `xadrez`:

```bash
javac -cp "lib/*" -d bin main/Main.java
java -cp "bin:lib/*" Main
```

No Windows, separe os caminhos do classpath com `;`:

```bat
javac -cp "lib\*" -d bin main\Main.java
java -cp "bin;lib\*" Main
```

Para executar dentro do VS Code/VSCodium, abra `main/Main.java` e use o botão **Run** ou a configuração de execução com o classpath acima.

## Como usar

1. O programa mostra o tabuleiro inicial e o prompt `Lance: `.
2. Digite o lance em coordenadas: origem e destino, como `e2e4` ou `g1f3`. Em promoção, acrescente a peça desejada, como `a7a8q`.
3. Se o lance for aceito, o tabuleiro é atualizado e o lado a jogar muda.
4. Se o lance for recusado, o programa imprime `Movimento Invalido` e pede outro lance sem alterar o tabuleiro.
5. O programa repete o tabuleiro e o prompt até detectar xeque-mate ou empate.

Exemplo de saída (lance `e2e4`):

```
r n b q k b n r
p p p p p p p p
. . . . . . . .
. . . . . . . .
. . . . . . . .
. . . . . . . .
P P P P P P P P
R N B Q K B N R
S i d e :   W H I T E
Lance: e2e4

r n b q k b n r
p p p p p p p p
. . . . . . . .
. . . . . . . .
. . . . P . . .
. . . . . . . .
P P P P . P P P
R N B Q K B N R
S i d e :   B L A C K
Lance: 
```

O espaçamento entre os caracteres do tabuleiro e da linha `Side` vem de `replaceAll(".", "$0 ")` aplicado ao texto inteiro.

## Classes

### `Main`

Concentra todo o fluxo do jogo:

- Cria `Board` (posição inicial) e `Scanner(System.in)`.
- `while (!(board.isMated()) || board.isDraw())`: loop principal da partida.
- Imprime `board.toString().replaceAll(".", "$0 ").trim()` e o prompt `Lance: `.
- Lê a linha com `entrada.nextLine()` e remove espaços com `replace(" ", "")`.
- Cria `new Move(lance, board.getSideToMove())` com o texto digitado.
- Se `board.isMoveLegal(move, true)` for verdadeiro, executa `board.doMove(move)`; senão imprime `Movimento Invalido`.
- Imprime uma linha em branco ao fim de cada iteração e fecha o `Scanner` ao sair do loop.

## Dívida técnica e refatoração futura

O fluxo básico está funcional, mas ainda há três pendências:

- **Condição de parada incorreta:** `while (!(board.isMated()) || board.isDraw())` continua rodando quando `isDraw()` é verdadeiro, pois usa `||` em vez de `&&`. O correto é `while (!board.isMated() && !board.isDraw())`. Ao sair do loop, o programa não informa se houve xeque-mate ou empate.

- **Movimento das peças não é validado:** `isMoveLegal(move, true)` confere apenas a configuração resultante (peça na origem, lado correto, rei fora de xeque, roque, promoção), não o formato do movimento. Na prática, `e2e5` e `b1b3` são aceitos. O ideal é conferir com `board.legalMoves().contains(move)` antes de executar.

- **Entrada malformada derruba o programa:** `new Move(lance, board.getSideToMove())` supõe 4 ou 5 caracteres e casas válidas. Texto curto, casa inexistente (ex.: `z9z9`) ou fim de entrada gera exceção não tratada. Validar o formato e tratar exceções resolve.
