# 🧩 Jogo da Velha em Java

Este projeto implementa um **Jogo da Velha (Tic-Tac-Toe)** em **Java**, com interface gráfica usando **Swing** e partidas contra um bot inteligente. O objetivo é proporcionar uma experiência interativa com gerenciamento de jogadores e placar de vitórias.

---

## 🎮 Funcionalidades

### Tela Inicial
- Exibe a lista de jogadores cadastrados.
- Mostra o **placar de vitórias** de cada jogador.
- Permite selecionar qual jogador irá jogar.

### Cadastro de Jogadores
- Tela para **criar novos jogadores**, solicitando:
  - Nome do jogador.
  - Número de matrícula **único**.

### Modo de Jogo
- O jogador **joga apenas contra o bot**.
- O bot joga automaticamente, seguindo uma estratégia:
  1. Prioriza sempre a sua própria vitória.
  2. Se não puder vencer, verifica se o jogador tem chance de vitória e tenta impedir.
  3. Se não houver vitória possível para nenhum dos dois, faz jogadas estratégicas para se aproximar da vitória.

### Outros Recursos
- Verificação automática de vitória ou empate.
- Reinício de partidas sem necessidade de reiniciar o aplicativo.

---

## 🛠️ Tecnologias Utilizadas
- **Linguagem**: Java
- **Biblioteca Gráfica**: Swing (javax.swing)
- **IDE Recomendada**: IntelliJ IDEA, Eclipse ou NetBeans

---

## 📝 English Version

# 🧩 Tic-Tac-Toe in Java

This project implements a **Tic-Tac-Toe** game in **Java**, with a graphical interface using **Swing** and matches against an intelligent bot. The goal is to provide an interactive experience with player management and victory tracking.

---

## 🎮 Features

### Main Screen
- Displays the list of registered players.
- Shows the **victory scoreboard** for each player.
- Allows selecting which player will play.

### Player Registration
- Screen to **create new players**, requesting:
  - Player name.
  - Unique registration number.

### Game Mode
- Players can **only play against the bot**.
- The bot plays automatically following a strategy:
  1. Always prioritizes its own victory.
  2. If it cannot win, it checks if the player can win and tries to block.
  3. If neither can win immediately, it makes strategic moves to approach victory.

### Other Features
- Automatic win or draw detection.
- Ability to restart matches without restarting the application.
