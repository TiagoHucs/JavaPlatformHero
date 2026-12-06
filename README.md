# Java Platform Hero

Jogo de plataforma 2D feito em Java e Swing. O projeto contém uma janela com loop de jogo a 60 FPS, movimento e pulo, câmera horizontal, obstáculos, nuvens decorativas e três fases em sequência.

## Requisitos

- JDK 11 ou superior
- IntelliJ IDEA (opcional)

## Executar

Abra o projeto no IntelliJ IDEA e execute `com.javaplatformhero.Main`.

Também é possível compilar e executar pelo PowerShell, na raiz do projeto:

```powershell
New-Item -ItemType Directory -Force out
javac -d out (Get-ChildItem .\src -Recurse -Filter *.java | ForEach-Object { $_.FullName })
java -cp out com.javaplatformhero.Main
```

Controles: **A/D** ou **setas esquerda/direita** para andar; **W**, **seta para cima** ou **espaço** para pular.

## Organização do código

```text
src/
└── com/javaplatformhero/
    ├── Main.java                     # Inicialização da aplicação
    ├── game/
    │   ├── GameWorld.java            # Estado e atualização do mundo/câmera
    │   ├── entity/
    │   │   ├── Player.java           # Movimento, física e desenho do jogador
    │   │   ├── Platform.java         # Chão da fase
    │   │   ├── BoxObstacle.java      # Caixa e colisão
    │   │   ├── Goal.java             # Ponto de chegada
    │   │   └── Cloud.java            # Decoração do cenário
    │   └── level/
    │       ├── LevelDefinition.java  # Contrato de configuração das fases
    │       ├── LevelOne.java         # Configuração da fase 1
    │       ├── LevelTwo.java         # Configuração da fase 2
    │       ├── LevelThree.java       # Configuração da fase 3
    │       ├── LevelTransitions.java # Sequência de fases
    │       ├── LevelId.java          # Identificador das fases
    │       └── BoxObstaclePlacement.java
    ├── input/
    │   └── GameInput.java            # Mapeamento de teclado
    └── ui/
        ├── GameWindow.java           # Janela Swing
        └── GamePanel.java            # Renderização e loop de frames
```

## Criar ou customizar uma fase

1. Crie uma classe no pacote `com.javaplatformhero.game.level` que implemente `LevelDefinition`.
2. Defina o identificador (`LevelId`), nome, largura em telas, altura do chão, posição inicial do jogador e posição da chegada.
3. Retorne os obstáculos em `getObstacles()`. A posição horizontal é normalizada em relação à largura do mundo: `0.0` é o início e `1.0` é o fim. Cada `BoxObstaclePlacement` informa posição, largura e altura.
4. Adicione o identificador ao enum `LevelId`.
5. Configure a sequência em `LevelTransitions`. O mapa associa a fase atual à próxima. No exemplo, a fase 3 volta à fase 1.

`GameWorld` instancia e apresenta as fases, enquanto as classes de configuração mantêm os dados de cada fase separados da lógica de jogo. Elementos jogáveis devem ficar no pacote `game.entity`; controles de entrada ficam em `input`; janela e desenho ficam em `ui`.

## Próximos passos sugeridos

- Adicionar testes para colisões, física e transições de fases.
- Separar a lógica do jogo do Swing para permitir testes automatizados mais simples.
- Expandir o formato de fase para incluir plataformas elevadas, inimigos e itens.
