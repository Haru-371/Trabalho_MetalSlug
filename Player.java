
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;

public class Player {

    private int x; // pos inicial do player em x e y
    private int y;

    private int width; // tamanho do player
    private int height;

    private int ground; // pos do chao em y

    private boolean jumping = false;
    private boolean goingUp = false;

    private int jumpHeight = 100;
    private int jumpSpeed = 10;
    private int jumpStartY;

    private BufferedImage image;

    public Player(int x, int y, int width, int height) { // construtor do player

        this.x = x;
        this.y = y;
        this.ground = y; // definir a pos do chao como a pos inicial do player

        this.width = width;
        this.height = height;

        try { //try catch pra carregar a img do player
            image = ImageIO.read(getClass().getResource("/player.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void moveLeft() { //metodo pra mover o player pra esquerda e direita
        x -= 10;
    }

    public void moveRight() {
        x += 10;
    }

    public void jump() {
        if (!jumping) {
            jumping = true;
            goingUp = true;
            jumpStartY = y;
        }
    }

    public void draw(Graphics g) { //metodo pra desenhar o player na tela
        g.drawImage(image, x, y, width, height, null);
    }

    public int getX() { //metodos get pra pegar a pos do player
        return x;
    }

    public int getY() {
        return y;
    }

    public void update() {
        if (jumping) {
            if (goingUp) {
                y -= jumpSpeed;
                if (y <= jumpStartY - jumpHeight) {
                    goingUp = false;
                }
            } else {
                y += jumpSpeed;
                if (y >= ground) {
                    y = ground;
                    jumping = false;
                }
            }
        }
    }
}
