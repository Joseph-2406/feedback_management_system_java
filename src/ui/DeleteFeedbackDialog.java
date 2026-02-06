package ui;

import dao.FeedbackDAO;

import javax.swing.*;
import java.awt.*;

public class DeleteFeedbackDialog extends JDialog {

    public DeleteFeedbackDialog(JFrame parent) {
        super(parent, "Delete Feedback", true);
        setSize(250, 150);
        setLayout(new GridLayout(2,2,10,10));

        JTextField id = new JTextField();
        JButton delete = new JButton("Delete");

        add(new JLabel("Feedback ID")); add(id);
        add(new JLabel()); add(delete);

        delete.addActionListener(e -> {
            new FeedbackDAO().deleteFeedback(Integer.parseInt(id.getText()));
            JOptionPane.showMessageDialog(this, "Deleted Successfully");
            dispose();
        });

        setLocationRelativeTo(parent);
        setVisible(true);
    }
}
