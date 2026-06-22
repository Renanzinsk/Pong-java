# Pong em Java Puro 🏓

Um recriação do clássico jogo arcade Pong, desenvolvido 100% do zero utilizando **Java SE puro**, sem a utilização de frameworks externos ou game engines. 

Este projeto foi construído como um desafio de lógica de programação, focado em entender os fundamentos de renderização gráfica 2D, física computacional, gerenciamento de estado e orientação a objetos.

## 🚀 Funcionalidades

* **Física e Colisões (AABB):** Sistema de detecção de colisão desenvolvido matematicamente para calcular o rebatimento da bolinha nas paredes e nas raquetes.
* **Game Loop Autônomo:** Implementação de um loop contínuo nativo (via `javax.swing.Timer`) operando a 60 FPS.
* **Movimentação Fluida:** Gerenciamento de estado de teclado (via `KeyListener`) que permite aos dois jogadores moverem suas raquetes simultaneamente sem *delay* ou travamentos do sistema operacional.
* **Interface Dinâmica:** Navegação de telas gerenciada por `CardLayout`, incluindo Menu Inicial, Tela de Jogo e Tela de Vitória.
* **Sistema de Pontuação:** Placar em tempo real, com condição de vitória definida em 12 pontos.

## 🛠️ Tecnologias Utilizadas

* **Linguagem:** Java (Java SE)
* **Interface Gráfica:** Java Swing e AWT (`JFrame`, `JPanel`, `Graphics`)
* **Estrutura de Layout:** `GridBagLayout` e `CardLayout`
* **Controle de Eventos:** `KeyListener` e `ActionListener`

## 🎮 Controles do Jogo

O jogo foi projetado para multiplayer local (dois jogadores no mesmo teclado):

* **Jogador 1 (Esquerda):** * Mover para Cima: `W`
  * Mover para Baixo: `S`
* **Jogador 2 (Direita):**
  * Mover para Cima: `Seta para Cima`
  * Mover para Baixo: `Seta para Baixo`

## ⚙️ Como Executar na Sua Máquina

Certifique-se de ter o **Java Development Kit (JDK)** instalado no seu computador.

1. Clone este repositório:
   ```bash
   git clone [https://github.com/Renanzinsk/Pong-java.git](https://github.com/Renanzinsk/Pong-java.git)