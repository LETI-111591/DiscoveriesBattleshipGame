# Discoveries Battleship Game

**Aplicação Online (SnapDeploy):** [https://battleship-game-bca1b.containers.snapdeploy.app](https://battleship-game-bca1b.containers.snapdeploy.app)

---

### LETI - ISCTE

| Número | Nome |
| :--- | :---: |
| 122637 | Daniel Sequeira |
| 111591 | Manuel Pereira |
| 129789 | José Salvação |
| 129807 | Martim Fonseca |

---


## Tipos de Navios
O jogo inclui vários navios, inspirados em embarcações navais atuais e em navios utilizados na altura dos Descobrimentos.

**Galeão - Porta-aviões** (Galleon) era um navio com capacidade de deslocar 1200 toneladas, é representado neste jogo como um porta-aviões e ocupa 5 casas no tabuleiro, cada jogador tem acesso a 1 embarcação deste tipo. (https://pt.wikipedia.org/wiki/Gale%C3%A3o)

**Fragata - Navio com 4 canhões** (Frigate) era um navio de guerra associado a funções de combate, ocupa 4 casas no tabuleiro e cada jogador tem acesso a 1 Fragata.(https://pt.wikipedia.org/wiki/Fragata)

**Nau - Navio com 3 canhões** (Carrack) era um navio de grande porte usados em viagens de grande curso, apesar de inicialmente terem sido criadas para transporte de mercadorias, acabaram por ser adaptadas para combate. Neste jogo ocupa 3 casas no tabuleiro e cada jogador tem acesso a 2 embarcações deste tipo. (https://pt.wikipedia.org/wiki/Nau)

**Caravela - Navio com 2 canhões** (Caravel) era uma embarcação veloz, fácil de manobrar e capaz de bolinar, muito útil em mares com ventos inconstantes. Ocupa 3 casas no tabuleiro e cada jogador tem acesso a 3 Caravelas. (https://pt.wikipedia.org/wiki/Caravela)

**Barca - Submarino** (Barge) foi uma pequena embarcação a vela de um só mastro, usada no início da expansão marítima portuguesa no século XV para a navegação costeira e exploração inicial da costa ocidental africana. Ocupa apenas 1 casa no tabuleiro e cada jogador tem acesso a 4 Barcas

---


## Regras
**Batalha Naval** é um jogo para dois jogadores em que cada jogador tenta localizar e afundar todos os navios do adversário antes que os seus próprios navios sejam destruídos.

Cada jogador possui um tabuleiro onde coloca os seus navios e outro onde regista os disparos efetuados contra o adversário.

### Objetivo
O unico objetivo do jogo é encontrar e afundar os navios adversários antes de que os o adversário encontre e afunde os seus.
Ganha quem conseguir afundar os navios aversários primeiro.

### Tabuleiro
Cada jogador pussui dois tabuleiros 10x10
Cada tabuleiro representa um mar (mar adversário e o seu mar).
* **Tabuleiro próprio**: usado para posicionar os próprios navios
* **Tabuleiro de ataque**: usado para atacar certas posições

### Turnos

Os jogadores jogam alternadamente.

Durante o seu turno, o jogador:

1. Escolhe uma coordenada do tabuleiro adversário.
2. Indica a coordenada, por exemplo `E7`.
3. O adversário verifica se existe algum navio nessa posição.

   * **Água** — nenhum navio foi atingido.
   * **Atingido** — uma parte de um navio foi atingida.
   * **Afundado** — a última parte desse navio foi atingida.
5. O resultado é registado no tabuleiro de ataque.

Depois, o turno passa para o outro jogador.

