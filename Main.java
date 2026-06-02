import javax.swing.JFrame;


public class Main {
    public static void main(String[] args) {

        JFrame janela = new JFrame("Metal Slug Java");

        JanelaJogo painel = new JanelaJogo();

        janela.add(painel);
        janela.pack();

        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLocationRelativeTo(null);
        janela.setResizable(false);
        janela.setVisible(true);
    }
}