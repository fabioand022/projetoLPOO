# Board Game Engine (LPOO 2026.2)

Game Engine em Java para jogos de tabuleiro. **Os jogos não estão no código:** cada jogo é um
arquivo JSON em `games/`; a Engine lê o arquivo, valida, monta os objetos e executa a partida no terminal.

## Compilar, executar e testar

Requer JDK 17+ (testado com 21). A partir da raiz do projeto:

```bash
./build.sh                          # compila em ./bin
java -cp bin Main                   # menu com os jogos de games/
java -cp bin Main games/damas.json  # executa um arquivo diretamente
./test.sh                           # 63 testes + teste de variações inválidas do JSON
```

Windows (sem precisar digitar comandos):

```bat
build.bat                  :: compila em .\bin
run.bat                    :: compila (se ainda não compilou) e abre o menu de jogos
run.bat games\damas.json   :: executa um arquivo diretamente
test.bat                   :: roda os testes
```

O `run.bat` pode ser executado com duplo clique ou pelo `cmd`/PowerShell (neste, use `.\run.bat`).

Manual (sem scripts): `javac -d bin $(find src -name '*.java')` e `java -cp bin Main`.
Durante o jogo:
- `sair` em qualquer pergunta encerra o programa; no nome do jogador, `bot` cria um computador (jogadas aleatórias).
- `ajuda` lista as jogadas possíveis.
- Em jogos de mover peças, digite origem e destino (`6 1 5 2`) ou só a peça (`6 1`) para ver os destinos possíveis.
- Em terminais interativos a tela usa cores e é limpa a cada jogada; use `NO_COLOR=1` para desligar as cores.

## Jogos incluídos (todos só JSON)

| Arquivo | Recursos combinados |
|---|---|
| `jogo_da_velha.json`, `jogo_da_velha_5x5.json`, `jogo_da_velha_3_jogadores.json` | posicionamento + alinhamento (só mudam parâmetros) |
| `connect_four.json` | posicionamento com gravidade + alinhamento |
| `damas.json` | preenchimento xadrez + passo diagonal + salto obrigatório em cadeia + eliminação/bloqueio |
| `reversi.json` | setup explícito + captura FLIP exigida + passar a vez + maioria de peças |
| `corrida.json` | passo + captura por substituição + chegada a linha alvo |
| `hasami_shogi.json` | deslize + captura por cerco + limite de jogadas |

## Esquema do arquivo de configuração

Linhas/colunas/jogadores são **1-based** no JSON. Textos de tipo aceitam atalho: `"placement": "EMPTY_POSITION"`.

```jsonc
{
  "game": "Nome",
  "board":   { "rows": 8, "columns": 8, "blocked": [[1,1]] },            // blocked opcional
  "players": { "count": 2, "symbols": ["X","O"], "forward": ["DOWN","UP"] },  // forward opcional
  "setup":   { ... },                                                    // opcional (padrão EMPTY)
  "rules": {
    "placement": ...   // OU "movement": ...  (exatamente um)
    "capture":   ...,                          // opcional
    "winCondition": {...} / "winConditions": [...],   // pelo menos uma
    "drawCondition": {...} / "drawConditions": [...]  // padrão: BOARD_FULL se for posicionamento
  },
  "turns": { "startingPlayer": 1, "passWhenNoMoves": false }             // opcional
}
```

| Seção | Tipos (`"type"`) e parâmetros |
|---|---|
| `setup` | `EMPTY` · `FILL_ROWS` (`fill:[{player,rows:[..]}]`, `pattern`: `ALL`/`CHECKERBOARD`) · `EXPLICIT` (`pieces:[{player,row,column}]`) |
| `placement` | `EMPTY_POSITION` · `GRAVITY_COLUMN` (`direction`: `DOWN`/`UP`) |
| `movement` | `STEP` (`directions`, `distance`=1) · `SLIDE` (`directions`, `maxDistance`, 0 = ilimitado) |
| `capture` | `NONE` · `JUMP` · `REPLACEMENT` · `SANDWICH` · `FLIP` — opções `mandatory`, `required`, `chain`, `directions` |
| `winCondition` | `ALIGNMENT` (`quantity`) · `ELIMINATION` · `REACH_POSITION` (`targets:[{player,row,column}]`, aceita `"FIRST"`/`"LAST"`) · `BLOCKED_OPPONENT` · `MOST_PIECES` |
| `drawCondition` | `BOARD_FULL` · `MOVE_LIMIT` (`moves`) · `NO_LEGAL_MOVES` |

Conjuntos de direção: `ORTHOGONAL`, `DIAGONAL`, `ALL`, `FORWARD`, `FORWARD_DIAGONAL`, `FORWARD_AND_SIDES`
(os `FORWARD*` dependem do jogador: `forward` define se a "frente" é `DOWN` ou `UP`).

Erros de configuração são mostrados sem stack trace, por exemplo:
`Regra de vitória 'SUPER_WIN' não reconhecida.` + lista dos tipos disponíveis.
Campos desconhecidos geram **aviso** (não erro).

## Estrutura

```
build.sh, build.bat     compilam em ./bin
run.bat                 compila (se preciso) e executa no Windows
test.sh, test.bat       compilam e executam os testes
src/Main.java
src/engine/model/       Position, Direction(Set), Piece, Player, Move, BoardView, GameView
src/engine/core/        Board (escrita package-private), Game, GameRules, MoveResult, TurnSettings
src/engine/rules/       interfaces (ActionRule, CaptureRule, WinCondition, DrawCondition...)
  placement/ movement/ capture/ win/ draw/ setup/   implementações
src/engine/config/      JsonParser, ConfigNode, Registry, RuleRegistries, GameLoader, GameConfig
src/engine/ui/          TerminalUI, BoardRenderer, RandomBot
test/                   EngineTests.java e FuzzTests.java (sem dependências)
games/                  configurações dos jogos
docs/                   diagrama de classes e guia de extensão
```

Mais detalhes: `docs/DIAGRAMA_DE_CLASSES.md` e `docs/EXTENSIBILIDADE.md`.
