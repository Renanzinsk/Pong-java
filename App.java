import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Toolkit;
import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;

public class App {

    static int raqueteEsquerdaY = 150;
    static int raqueteDireitaY = 150;
    
    static int bolaX = 390;
    static int bolaY = 190;
    static int size = 20; 
    static int speedX = 5; 
    static int speedY = 5; 

    static boolean upPressionado = false;
    static boolean downPressionado = false;
    static boolean wPressionado = false;
    static boolean sPressionado = false;

    static int pontosEsquerda = 0;
    static int pontosDireita = 0;

    static TelaDoJogo painel; 
    static CardLayout cardLayout;
    static JPanel painelPrincipal;
    static Timer timerDoJogo;
    
    static JLabel labelVencedor; 

    static class TelaDoJogo extends JPanel {
        public TelaDoJogo() {
            setBackground(Color.BLACK);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.setColor(Color.WHITE);

            g.fillRect(50, raqueteEsquerdaY, 20, 100); 
            g.fillRect(730, raqueteDireitaY, 20, 100);
            g.fillOval(bolaX, bolaY, size, size);

            g.setFont(new Font("Monospaced", Font.BOLD, 24));
            g.drawString(pontosEsquerda + "   " + pontosDireita, 360, 40);
        }
    }

    private static void atualizarLogicaDoJogo() {
        
        int velocidadeRaquete = 6; 
        int limiteInferior = painel.getHeight() - 100; 

        // Movimento
        if (wPressionado && raqueteEsquerdaY > 0) {
            raqueteEsquerdaY -= velocidadeRaquete; 
        }
        if (sPressionado && raqueteEsquerdaY < limiteInferior) {
            raqueteEsquerdaY += velocidadeRaquete; 
        }
        
        if (upPressionado && raqueteDireitaY > 0) {
            raqueteDireitaY -= velocidadeRaquete; 
        }
        if (downPressionado && raqueteDireitaY < limiteInferior) {
            raqueteDireitaY += velocidadeRaquete; 
        }
        
        bolaX += speedX;
        bolaY += speedY;

        // Colisão Teto e Chão
        if (bolaY <= 0 || bolaY >= painel.getHeight() - size) {
            speedY = -speedY; 
        }

        if (bolaX <= 70 && bolaY + size >= raqueteEsquerdaY && bolaY <= raqueteEsquerdaY + 100) {
            speedX = -speedX; 
            bolaX = 70; 
        }

        if (bolaX + size >= 730 && bolaY + size >= raqueteDireitaY && bolaY <= raqueteDireitaY + 100) {
            speedX = -speedX; 
            bolaX = 730 - size; 
        }

        // Ponto Marcado
        if (bolaX < 0) {
            pontosDireita++;
            bolaX = 390;
            bolaY = 190;
            speedX = 5;
            speedY = 5;
        } else if (bolaX > painel.getWidth()) {
            pontosEsquerda++;
            bolaX = 390;
            bolaY = 190;
            speedX = 5;
            speedY = 5;
        }

        if (pontosEsquerda >= 12) {
            timerDoJogo.stop();
            labelVencedor.setText("Jogador 1 VENCEU!");
            cardLayout.show(painelPrincipal, "TELA_VITORIA");
        } else if (pontosDireita >= 12) {
            timerDoJogo.stop();
            labelVencedor.setText("Jogador 2 VENCEU!");
            cardLayout.show(painelPrincipal, "TELA_VITORIA");
        }

        painel.repaint();
        Toolkit.getDefaultToolkit().sync(); 
    }

    static class TesteTecla implements KeyListener {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_UP) upPressionado = true;
            if (e.getKeyCode() == KeyEvent.VK_DOWN) downPressionado = true;
            if (e.getKeyCode() == KeyEvent.VK_W) wPressionado = true;
            if (e.getKeyCode() == KeyEvent.VK_S) sPressionado = true;
        }

        @Override
        public void keyReleased(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_UP) upPressionado = false;
            if (e.getKeyCode() == KeyEvent.VK_DOWN) downPressionado = false;
            if (e.getKeyCode() == KeyEvent.VK_W) wPressionado = false;
            if (e.getKeyCode() == KeyEvent.VK_S) sPressionado = false;
        }

        @Override
        public void keyTyped(KeyEvent e) {} 
    }

    private static void resetarJogo() {
        pontosEsquerda = 0;
        pontosDireita = 0;
        bolaX = 390;
        bolaY = 190;
        speedX = 5;
        speedY = 5;
        raqueteEsquerdaY = 150;
        raqueteDireitaY = 150;
        if (labelVencedor != null) labelVencedor.setText("");
        if (timerDoJogo != null) timerDoJogo.stop();
    }

    private static void criarJanela() {
        JFrame frame = new JFrame("Pong em Java");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 400);
        frame.setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        painelPrincipal = new JPanel(cardLayout);

        painel = new TelaDoJogo();
        JPanel menuPanel = criarTelaDeMenu();
        JPanel vitoriaPanel = criarTelaDeVitoria();

        painelPrincipal.add(menuPanel, "TELA_MENU");
        painelPrincipal.add(painel, "TELA_JOGO");
        painelPrincipal.add(vitoriaPanel, "TELA_VITORIA");

        frame.add(painelPrincipal);

        // Adicionamos o listener e o foco diretamente no painel do jogo
        painel.setFocusable(true);
        painel.addKeyListener(new TesteTecla());

        timerDoJogo = new Timer(16, e -> atualizarLogicaDoJogo());

        frame.setVisible(true);
    }

    private static JPanel criarTelaDeMenu() {
        JPanel menuPanel = new JPanel();
        menuPanel.setBackground(Color.BLACK);
        
        menuPanel.setLayout(new GridBagLayout()); 
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); 
        gbc.gridx = 0;

        JButton btnIniciar = new JButton("INICIAR JOGO");
        JButton btnSair = new JButton("SAIR");

        btnSair.addActionListener(e -> {
            System.exit(0); 
        });

        btnIniciar.addActionListener(e -> {
            resetarJogo();
            cardLayout.show(painelPrincipal, "TELA_JOGO");
            painel.requestFocusInWindow(); 
            timerDoJogo.start(); 
        });

        gbc.gridy = 0;
        menuPanel.add(btnIniciar, gbc);
        gbc.gridy = 1;
        menuPanel.add(btnSair, gbc);

        return menuPanel;
    }

    private static JPanel criarTelaDeVitoria() {
        JPanel vitoriaPanel = new JPanel();
        vitoriaPanel.setBackground(Color.BLACK);

        // Inicializa a label global
        labelVencedor = new JLabel();
        labelVencedor.setForeground(Color.WHITE);
        labelVencedor.setFont(new Font("Monospaced", Font.BOLD, 36));

        JButton btnVoltar = new JButton("VOLTAR AO MENU");
        btnVoltar.addActionListener(e -> {
            resetarJogo();
            cardLayout.show(painelPrincipal, "TELA_MENU");
        });

        vitoriaPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(10, 10, 20, 10);
        vitoriaPanel.add(labelVencedor, gbc);

        gbc.gridy = 1;
        gbc.insets = new Insets(10, 10, 10, 10);
        vitoriaPanel.add(btnVoltar, gbc);

        return vitoriaPanel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(App::criarJanela);
    }
}