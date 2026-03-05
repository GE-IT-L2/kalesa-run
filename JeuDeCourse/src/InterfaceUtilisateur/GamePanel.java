import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class GamePanel extends JPanel implements Runnable, KeyListener {

    Thread gameThread;
    final int FPS = 60;

    int screenWidth = 1000;
    int screenHeight = 500;

    // Position voiture (fixée à l'écran)
    int carScreenX = 200;
    int carY = 320;
    int carWidth = 140;
    int carHeight = 50;

    // Monde
    double worldX = 0;
    double finishLine = 12000; // 1/4 mile approximatif

    // Moteur
    double rpm = 1000;
    double maxRPM = 8000;
    double redLine = 7000;

    int gear = 1;
    int maxGear = 5;

    double[] gearRatio = {0, 3.2, 2.4, 1.8, 1.3, 1.0};

    double speed = 0;
    boolean accelerating = false;
    boolean nitro = false;

    long startTime;
    long finishTime;
    boolean raceFinished = false;

    public GamePanel() {
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.BLACK);
        this.setFocusable(true);
        this.addKeyListener(this);

        startTime = System.currentTimeMillis();
        startGameThread();
    }

    public void startGameThread() {
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {

        double drawInterval = 1000000000 / FPS;
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;

        while (gameThread != null) {

            currentTime = System.nanoTime();
            delta += (currentTime - lastTime) / drawInterval;
            lastTime = currentTime;

            if (delta >= 1) {
                update();
                repaint();
                delta--;
            }
        }
    }

    public void update() {

        if (raceFinished) return;

        if (accelerating) {
            rpm += 120;

            if (rpm > maxRPM) {
                rpm = maxRPM;
            }
        } else {
            rpm -= 80;
            if (rpm < 1000) rpm = 1000;
        }

        speed = (rpm / maxRPM) * gearRatio[gear] * 10;

        if (nitro) {
            speed *= 1.3;
        }

        worldX += speed;

        if (worldX >= finishLine) {
            raceFinished = true;
            finishTime = System.currentTimeMillis();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        // Route
        g2.setColor(Color.DARK_GRAY);
        g2.fillRect(0, 380, screenWidth, 120);

        // Ligne d'arrivée
        int finishScreenX = (int)(finishLine - worldX) + carScreenX;
        g2.setColor(Color.WHITE);
        g2.fillRect(finishScreenX, 380, 10, 120);

        // Voiture
        g2.setColor(Color.RED);
        g2.fillRect(carScreenX, carY, carWidth, carHeight);

        // Barre RPM
        g2.setColor(Color.GRAY);
        g2.fillRect(200, 50, 600, 20);

        if (rpm < redLine) {
            g2.setColor(Color.GREEN);
        } else {
            g2.setColor(Color.RED);
        }

        int rpmWidth = (int)((rpm / maxRPM) * 600);
        g2.fillRect(200, 50, rpmWidth, 20);

        // Texte
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.BOLD, 20));
        g2.drawString("Gear: " + gear, 50, 50);
        g2.drawString("RPM: " + (int)rpm, 50, 80);
        g2.drawString("Speed: " + (int)speed, 50, 110);

        long currentTime = System.currentTimeMillis();
        double time = (currentTime - startTime) / 1000.0;
        g2.drawString("Time: " + String.format("%.2f", time), 50, 140);

        if (raceFinished) {
            double finalTime = (finishTime - startTime) / 1000.0;
            g2.setFont(new Font("Arial", Font.BOLD, 40));
            g2.setColor(Color.YELLOW);
            g2.drawString("FINISH! Time: " + finalTime + "s", 300, 250);
        }

        g2.dispose();
    }

    @Override
    public void keyPressed(KeyEvent e) {

        int code = e.getKeyCode();

        if (code == KeyEvent.VK_UP) {
            accelerating = true;
        }

        if (code == KeyEvent.VK_SPACE) {
            if (gear < maxGear) {

                if (rpm > redLine && rpm < maxRPM) {
                    rpm = 5000; // bon shift
                } else {
                    rpm -= 2000; // mauvais shift
                    if (rpm < 1000) rpm = 1000;
                }

                gear++;
            }
        }

        if (code == KeyEvent.VK_N) {
            nitro = true;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {

        if (e.getKeyCode() == KeyEvent.VK_UP) {
            accelerating = false;
        }

        if (e.getKeyCode() == KeyEvent.VK_N) {
            nitro = false;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {}
}