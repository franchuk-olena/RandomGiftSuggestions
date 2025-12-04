package ui;

import javax.swing.*;
import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.awt.Rectangle;
import service.SendService;

/**
 * Клас відповідає за відображення красивої вітальної листівки у вікні Swing.
 * Дозволяє редагувати текст, автоматично підбирає кольори та іконку
 * залежно від свята та статі отримувача, а також надає можливість
 * зберігати листівку у вигляді PNG-зображення.
 */
public class GreetingWindowSwing {

    /**
     * Відображає графічне вікно зі згенерованою листівкою.
     *
     * @param name     повне ім'я друга
     * @param reason   свято або привід ("Birthday", "Women Day", "New Year" тощо)
     * @param greeting текст привітання
     * @param gender   стать отримувача ("male" або "female")
     */
    public static void show(String name, String reason, String greeting, String gender) {

        JFrame frame = new JFrame("🎀 Вітальна листівка");
        frame.setSize(600, 750);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        Color bg = chooseMainColor(reason, gender);
        Color card = chooseCardColor(reason, gender);

        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                setBackground(bg);
                g.setColor(card);
                g.fillRoundRect(20, 20, getWidth() - 40, getHeight() - 40, 40, 40);
            }
        };

        panel.setLayout(new BorderLayout(20, 20));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel title = new JLabel("🎀 Вітальна листівка 🎀", SwingConstants.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 28));

        JLabel info = new JLabel("<html><center>👤 Для: " + name +
                "<br>🎉 Привід: " + reason + "</center></html>", SwingConstants.CENTER);
        info.setFont(new Font("SansSerif", Font.PLAIN, 18));

        JPanel top = new JPanel(new GridLayout(2, 1));
        top.setOpaque(false);
        top.add(title);
        top.add(info);
        panel.add(top, BorderLayout.NORTH);

        ImageIcon icon = chooseImage(reason);
        Image scaled = icon.getImage().getScaledInstance(350, 250, Image.SCALE_SMOOTH);

        JLabel imgLabel = new JLabel(new ImageIcon(scaled), SwingConstants.CENTER);

        JTextArea textArea = new JTextArea(greeting);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setFont(new Font("Serif", Font.PLAIN, 18));

        JScrollPane scroll = new JScrollPane(textArea);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);

        JPanel center = new JPanel(new BorderLayout(15, 15));
        center.setOpaque(false);
        center.add(imgLabel, BorderLayout.NORTH);
        center.add(scroll, BorderLayout.CENTER);

        panel.add(center, BorderLayout.CENTER);

        JButton saveTextBtn = new JButton("💾 Зберегти текст");
        saveTextBtn.setFont(new Font("SansSerif", Font.BOLD, 18));
        saveTextBtn.addActionListener(e ->
                SendService.saveGreeting(
                        name,
                        java.time.LocalDate.now().toString(),
                        textArea.getText()
                )
        );

        JButton pngBtn = new JButton("🖼 Зберегти PNG");
        pngBtn.setFont(new Font("SansSerif", Font.BOLD, 18));
        pngBtn.addActionListener(e -> saveAsImage(frame, name + "_" + reason));

        JPanel bottom = new JPanel();
        bottom.setOpaque(false);
        bottom.add(saveTextBtn);
        bottom.add(pngBtn);

        panel.add(bottom, BorderLayout.SOUTH);

        frame.setContentPane(panel);
        frame.setVisible(true);
    }

    /**
     * Повертає основний фон листівки залежно від свята та статі.
     */
    private static Color chooseMainColor(String reason, String gender) {
        reason = reason.toLowerCase();

        if (reason.contains("birthday")) {
            return gender.equalsIgnoreCase("male")
                    ? new Color(180, 210, 255)
                    : new Color(255, 210, 230);
        }
        if (reason.contains("women")) return new Color(255, 150, 190);
        if (reason.contains("valentine")) return new Color(200, 0, 50);
        if (reason.contains("christmas")) return new Color(0, 100, 50);
        if (reason.contains("new year")) return new Color(120, 0, 30);

        return new Color(255, 240, 245);
    }

    /**
     * Повертає внутрішній колір картки.
     */
    private static Color chooseCardColor(String reason, String gender) {
        reason = reason.toLowerCase();

        if (reason.contains("birthday")) {
            return gender.equalsIgnoreCase("male")
                    ? new Color(140, 180, 230)
                    : new Color(245, 170, 200);
        }
        if (reason.contains("women")) return new Color(230, 120, 160);
        if (reason.contains("valentine")) return new Color(255, 90, 110);
        if (reason.contains("christmas")) return new Color(150, 110, 60);
        if (reason.contains("new year")) return new Color(180, 30, 60);

        return new Color(255, 200, 220);
    }

    /**
     * Повертає відповідну іконку свята.
     */
    private static ImageIcon chooseImage(String reason) {
        reason = reason.toLowerCase();

        if (reason.contains("birthday")) return new ImageIcon("resources/images/birthday.png");
        if (reason.contains("women")) return new ImageIcon("resources/images/women_day.png");
        if (reason.contains("christmas")) return new ImageIcon("resources/images/christmas.png");
        if (reason.contains("new year")) return new ImageIcon("resources/images/new_year.png");
        if (reason.contains("valentine")) return new ImageIcon("resources/images/valentine.png");

        return new ImageIcon("resources/images/default.png");
    }

    /**
     * Зберігає поточне вікно як PNG-файл.
     *
     * @param frame    вікно, яке знімається у PNG
     * @param fileName ім’я файлу без розширення
     */
    private static void saveAsImage(JFrame frame, String fileName) {
        try {
            Rectangle rect = frame.getBounds();
            BufferedImage image = new BufferedImage(rect.width, rect.height, BufferedImage.TYPE_INT_ARGB);
            frame.paint(image.getGraphics());

            File dir = new File("greetings");
            dir.mkdirs();

            File output = new File(dir, fileName + ".png");
            ImageIO.write(image, "png", output);

            JOptionPane.showMessageDialog(frame,
                    "Листівку збережено як PNG:\n" + output.getAbsolutePath(),
                    "Успіх!", JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame,
                    "Помилка при збереженні PNG!",
                    "Помилка", JOptionPane.ERROR_MESSAGE);
        }
    }
}
