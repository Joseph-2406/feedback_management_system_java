package ui;

import dao.FeedbackDAO;
import model.Feedback;

import javax.swing.*;
import java.awt.*;

public class AddFeedbackDialog extends JDialog {

    public AddFeedbackDialog(JFrame parent) {
        super(parent, "Add Feedback", true);
        setSize(300, 250);
        setLayout(new GridLayout(4,2,10,10));

        JTextField name = new JTextField();
        JTextField email = new JTextField();
        JTextArea message = new JTextArea();

        JButton submit = new JButton("Submit");

        add(new JLabel("Name")); add(name);
        add(new JLabel("Email")); add(email);
        add(new JLabel("Message")); add(message);
        add(new JLabel()); add(submit);

        submit.addActionListener(e -> {
            Feedback f = new Feedback();
            f.setName(name.getText());
            f.setEmail(email.getText());
            f.setMessage(message.getText());

            new FeedbackDAO().addFeedback(f);
            JOptionPane.showMessageDialog(this, "Feedback Added");
            dispose();
        });

        setLocationRelativeTo(parent);
        setVisible(true);
    }
}
