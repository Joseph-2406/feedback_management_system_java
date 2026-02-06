package ui;

import dao.FeedbackDAO;

import javax.swing.*;
import java.awt.*;

public class UpdateFeedbackDialog extends JDialog {

    public UpdateFeedbackDialog(JFrame parent) {
        super(parent, "Update Feedback", true);
        setSize(300, 180);
        setLayout(new GridLayout(3,2,10,10));

        JTextField id = new JTextField();
        JTextField message = new JTextField();

        JButton update = new JButton("Update");

        add(new JLabel("Feedback ID")); add(id);
        add(new JLabel("New Message")); add(message);
        add(new JLabel()); add(update);

        update.addActionListener(e -> {
            new FeedbackDAO().updateFeedback(
                    Integer.parseInt(id.getText()),
                    message.getText()
            );
            JOptionPane.showMessageDialog(this, "Updated Successfully");
            dispose();
        });

        setLocationRelativeTo(parent);
        setVisible(true);
    }
}
