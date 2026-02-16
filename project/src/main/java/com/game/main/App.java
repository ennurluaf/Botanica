package com.game.main;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;

import static com.game.help.Settings.*;

/**
 * Hello world!
 *
 */
public class App extends JPanel implements Runnable, MouseListener, MouseMotionListener, KeyListener {

    public Thread thread;
    public boolean running = false;

    public static HashMap<Character, Boolean> keys = new HashMap<>();

    public App(int width, int height) {
        this.setPreferredSize(new Dimension(width, height));
        this.setFocusable(true);
        this.setBackground(Color.BLACK);
        this.setMinimumSize(getPreferredSize());
        this.setMaximumSize(getPreferredSize());

        this.addMouseListener(this);
        this.addMouseMotionListener(this);
        this.addKeyListener(this);
    }

    public void start() {
        thread = new Thread(this);
        thread.start();
        running = true;
    }

    public void stop() {
        try {
            thread.join();
            running = false;
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void update(double delta) {
        // Update game logic here using delta for time-based movement
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // Render game graphics here
    }

    public void run() {
        long lastTime = System.nanoTime();
        long timer = System.currentTimeMillis();
        int frames = 0;

        while (running) {
            long now = System.nanoTime();
            long updateLength = now - lastTime;
            lastTime = now;

            double delta = updateLength / (double) OPTIMAL_TIME;

            // Update game logic
            update(delta);

            // Render the game
            repaint();

            frames++;

            // Sleep to maintain consistent frame rate
            try {
                long sleepTime = (lastTime - System.nanoTime() + OPTIMAL_TIME) / 1000000;
                if (sleepTime > 0) {
                    Thread.sleep(sleepTime);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            // Print FPS every second
            if (System.currentTimeMillis() - timer > 1000) {
                System.out.println("FPS: " + frames);
                frames = 0;
                timer += 1000;
            }
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Game");
        App app = new App(WIDTH, HEIGHT);
        frame.add(app);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        app.start();
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mousePressed(MouseEvent e) {
    }

    @Override
    public void mouseReleased(MouseEvent e) {
    }

    @Override
    public void mouseEntered(MouseEvent e) {
    }

    @Override
    public void mouseExited(MouseEvent e) {
    }

    @Override
    public void mouseDragged(MouseEvent e) {
    }

    @Override
    public void mouseMoved(MouseEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
        keys.put(e.getKeyChar(), true);
    }

    @Override
    public void keyReleased(KeyEvent e) {
        keys.put(e.getKeyChar(), false);
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }
}
