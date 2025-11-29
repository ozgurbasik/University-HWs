package Midterm_rewise;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class InputExample extends JFrame implements KeyListener, ActionListener {
    public Graphics g;
    public JPanel panel;
    public JPanel enterPanel;
    public CardLayout layout;
    public String scoreboard[];

    public InputExample(String title) {
        super(title);
        setBounds(550, 50, 700, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        layout = new CardLayout();
        panel = new JPanel(layout);
        add(panel);
        addKeyListener(this);
        setFocusable(true);
        setResizable(false);
        setVisible(true);

    }
    public void addCard(JPanel card, String name) {
        panel.add(card, name);
    }
    public void showCard(String cardName) {
        layout.show(panel, cardName);
    }
    public void New_High_Score(Graphics g) {
        g.setColor(Color.blue);
        g.fillRect(0, 0, 700, 700);
        //---------------------------------------------
        g.setColor(Color.red);
        g.fillRect(120, 220, 450, 175);
        g.setFont(new Font("MV Boli", Font.BOLD, 20));
        g.setColor(Color.white);
        g.drawString("New High Score!!!", 145, 310);
        //----------------------------------------------
        g.setColor(Color.red);
        g.fillRect(250, 600, 200, 50);
        g.setFont(new Font("MV Boli", Font.BOLD, 20));
        g.setColor(Color.white);
        g.drawString("Back (X)", 275, 630);


        JPanel inputPanel = new JPanel();
        JTextField textField = new JTextField(20);
        JButton submitButton = new JButton("Submit");

        submitButton.addActionListener(e -> {
            String input = textField.getText();
            System.out.println("Input: " + input);
        });

        inputPanel.add(textField);
        inputPanel.add(submitButton);

        // Set the layout manager
        inputPanel.setLayout(new FlowLayout());

        // Add the input panel to the frame
        panel.add(inputPanel, "inputPanel");

        // Show the input panel
        layout.show(panel, "inputPanel");

    }
    public void Draw_highscore(InputExample a) {
        enterPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                New_High_Score(g);

            }
        };
        a.addCard(enterPanel, "hishscore");
    }
    @Override
    public void keyPressed(KeyEvent e) {
        //ignore
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        //ignore
    }
    @Override
    public void keyTyped(KeyEvent e) {
        //ignore
    }
    @Override
    public void keyReleased(KeyEvent e) {
        //ignore
    }
    public static void main(String[] args) {
        InputExample a = new InputExample("ss");
        a.Draw_highscore(a);
        a.showCard("highscore");
    }
}