/*import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BouncingBalls extends JPanel implements ActionListener {
    private int x1 = 50, y1 = 50, x2 = 150, y2 = 150;
    private int dx1 = 2, dy1 = 2, dx2 = -2, dy2 = -2;
    private final int BALL_SIZE = 20;
    private Timer timer;

    public BouncingBalls() {
        timer = new Timer(10, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.RED);
        g.fillOval(x1, y1, BALL_SIZE, BALL_SIZE);
        g.setColor(Color.BLUE);
        g.fillOval(x2, y2, BALL_SIZE, BALL_SIZE);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (x1 < 0 || x1 > getWidth() - BALL_SIZE) dx1 = -dx1;
        if (y1 < 0 || y1 > getHeight() - BALL_SIZE) dy1 = -dy1;
        if (x2 < 0 || x2 > getWidth() - BALL_SIZE) dx2 = -dx2;
        if (y2 < 0 || y2 > getHeight() - BALL_SIZE) dy2 = -dy2;

        if (Math.abs(x1 - x2) < BALL_SIZE && Math.abs(y1 - y2) < BALL_SIZE) {
            dx1 = -dx1;
            dy1 = -dy1;
            dx2 = -dx2;
            dy2 = -dy2;
        }

        x1 += dx1;
        y1 += dy1;
        x2 += dx2;
        y2 += dy2;
        repaint();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Bouncing Balls");
        BouncingBalls panel = new BouncingBalls();
        frame.add(panel);
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}*/


//Code complet :
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class AnimationBoule extends JFrame {
    private Panneau pan = new Panneau();
    private JButton startButton = new JButton("Start");
    private JButton stopButton = new JButton("Stop");
    private boolean running = false;
    private Thread animationThread;

    public AnimationBoule() {
        this.setTitle("Animation Boule");
        this.setSize(400, 400);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);

        // Création du panneau contenant les boutons
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(startButton);
        buttonPanel.add(stopButton);

        // Ajout des composants
        this.add(pan, BorderLayout.CENTER);
        this.add(buttonPanel, BorderLayout.SOUTH);

        // Actions des boutons
        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!running) {
                    running = true;
                    startAnimation();
                }
            }
        });

        stopButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                running = false;
            }
        });

        this.setVisible(true);
    }

    private void startAnimation() {
        animationThread = new Thread(() -> {
            int x = pan.getPosX(), y = pan.getPosY();
            boolean backX = false, backY = false;

            while (running) {
                if (x < 0) backX = false;
                if (x > pan.getWidth() - 50) backX = true;
                if (y < 0) backY = false;
                if (y > pan.getHeight() - 50) backY = true;

                if (!backX) x++; else x--;
                if (!backY) y++; else y--;

                pan.setPosX(x);
                pan.setPosY(y);
                pan.repaint();

                try {
                    Thread.sleep(5);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        animationThread.start();
    }

    public static void main(String[] args) {
        new AnimationBoule();
    }
}

// Classe Panneau pour dessiner la boule
class Panneau extends JPanel {
    private int posX = 50, posY = 50;

    public int getPosX() { return posX; }
    public int getPosY() { return posY; }
    public void setPosX(int x) { this.posX = x; }
    public void setPosY(int y) { this.posY = y; }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.RED);
        g.fillOval(posX, posY, 50, 50);
    }
}


