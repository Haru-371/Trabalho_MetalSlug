import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class JanelaJogo extends JPanel implements KeyListener, ActionListener {

    private Player player;

    private boolean leftPressed;
    private boolean rightPressed;

    public JanelaJogo() { //construtor da janela do jogo

        player = new Player(100, 200, 200, 300); //pos inicial do player e tamanho

        setPreferredSize(new Dimension(800, 600)); //tam da janela
        setBackground(Color.WHITE); // cor de fundo

        addKeyListener(this); //key listener pra detectar as teclas pressionadas

        setFocusable(true);//garantir q o painel receba os eventos de teclado

        Timer timer = new Timer(16, this);//timer pra atualiza o jogo a cada 16ms 
        timer.start();

    }

    private void update() {

        if (leftPressed) {
            player.moveLeft();
        }

        if (rightPressed) {
            player.moveRight();
        }
        player.update();
    }

    @Override //metodo pra atualizar e redesenha o jogo
    public void actionPerformed(ActionEvent e) {
        update();
        repaint();
    }

    @Override //metodo pra desenhar o jogo
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        player.draw(g);
    }

    @Override //metodo pra ver quando uma tecla ta pressionada
    public void keyPressed(KeyEvent e) {

        if (e.getKeyCode() == KeyEvent.VK_A) {
            leftPressed = true;
        }

        if (e.getKeyCode() == KeyEvent.VK_D) {
            rightPressed = true;
        }
    }

    @Override//metodo pra ver quando uma tecla ta solta
    public void keyReleased(KeyEvent e) {

        if (e.getKeyCode() == KeyEvent.VK_A) {
            leftPressed = false;
        }

        if (e.getKeyCode() == KeyEvent.VK_D) {
            rightPressed = false;
        }

        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            player.jump();
        }
    }

    @Override//
    public void keyTyped(KeyEvent e) {
    }
}