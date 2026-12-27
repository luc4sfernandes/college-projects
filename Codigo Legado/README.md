# Código Legado

Projetos Java de código aberto com documentação e interface em português, preservados aqui como referência de estudo. A ideia é refatorar cada um no futuro, mantendo o código original intacto nesta pasta até lá.

Os arquivos foram copiados do histórico dos repositórios originais (sem a pasta `.git`), com autoria e links preservados abaixo.

## Estrutura

| Pasta | Dificuldade | Projeto | Origem |
| --- | --- | --- | --- |
| `Facil/ChuckTetris` | Fácil | [ChuckTetris](https://github.com/kaleupuskas/ChuckTetris) | Kaléu Caminha, Murilo Laghi e Robinson Zimmermann — UFSC, 2007 |
| `Medio/RemoteBattle` | Médio | [RemoteBattle](https://github.com/tulios/remotebattle) | tulios e Pedro Capaça — 2009 |
| `Dificil/JitaKyoei` | Difícil | [JitaKyoei](https://github.com/aecio/JitaKyoei) | Aecio Santos e wanSouza — 2009-2010 |

## Projetos

### Fácil — ChuckTetris (2007)

Clone de Tetris em Java Swing/AWT puro, com pacotes `modelo`, `visao` e `controle`, build Ant e `LEIAME.txt` em português. Escrito para a disciplina de Programação Orientada a Objetos II da UFSC.

- Repositório original: https://github.com/kaleupuskas/ChuckTetris
- Autores: Kaléu Caminha, Murilo Laghi, Robinson Zimmermann

### Médio — RemoteBattle (2009)

Batalha naval multiplayer em Swing + RMI, usando apenas a JDK. Pacotes `dominio`, `ui` e `remote`; instruções de compilação em `como_compilar.txt`.

- Repositório original: https://github.com/tulios/remotebattle
- Autores: tulios, Pedro Capaça

### Difícil — JitaKyoei (2009-2010)

Sistema de gestão em Swing com persistência DB4O e bibliotecas de UI (JGoodies, jCalendar, TableLayout, PgsLookAndFeel). Camadas `business`, `facade`, `model` e `view`, com MVC, Facade, Decorator e DAO. Inclui documentação (SRS, DER, diagramas) na pasta `documentos/` e testes JUnit em `test/`.

- Repositório original: https://github.com/aecio/JitaKyoei
- Autores: Aecio Santos, wanSouza

## Nota

Cada subpasta mantém o conteúdo original do projeto, incluindo documentação e bibliotecas necessárias para compilar. Os projetos serão refatorados futuramente em pastas próprias, sem alterar os originais.

## Licenças

Os repositórios originais não incluem arquivo de licença. O material está aqui apenas para estudo; consulte os autores antes de reutilizar qualquer código.
