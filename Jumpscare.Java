import javax.swing.*;
import java.awt.*;
import java.net.URL;
import javax.sound.sampled.*;

public class Jumpscare {
    public static void main(String[] args) {
        // 1. Setup the Frame (The Window)
        JFrame frame = new JFrame("Magic Optical Illusion");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 400);
        frame.setLayout(new BorderLayout());

        JLabel label = new JLabel("Stare at the center for 5 seconds...", SwingConstants.CENTER);
        frame.add(label, BorderLayout.NORTH);

        JButton startButton = new JButton("Start Illusion");
        frame.add(startButton, BorderLayout.CENTER);

        frame.setVisible(true);

        // 2. The Trigger
        startButton.addActionListener(e -> {
            startButton.setText("Processing...");
            
            // Wait 3 seconds in a separate thread so the UI doesn't freeze
            new Thread(() -> {
                try {
                    Thread.sleep(3000);
                    triggerScare(frame);
                } catch (InterruptedException ex) {
                    ex.printStackTrace();
                }
            }).start();
        });
    }

    public static void triggerScare(JFrame frame) {
        try {
            // 3. The Sound (Open Source Audio URL)
            URL soundUrl = new URL("https://actions.google.com/sounds/v1/horror/horror_ghast_scream.wav");
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundUrl);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();

            // 4. The Visual (Change window to full screen scary image)
            JLabel scareLabel = new JLabel();
            // Using a scary open source image
            URL imgUrl = new URL("https://openclipart.org/image/800px/216503");
            ImageIcon icon = new ImageIcon(imgUrl);
            scareLabel.setIcon(icon);

            // Clear the window and show the scare
            frame.getContentPane().removeAll();
            frame.setExtendedState(JFrame.MAXIMIZED_BOTH); // Go Fullscreen
            frame.setUndecorated(true); // Remove borders
            frame.add(scareLabel);
            frame.revalidate();
            frame.repaint();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

