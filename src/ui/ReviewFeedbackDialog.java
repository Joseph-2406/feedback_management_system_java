package ui;

import dao.FeedbackDAO;

import javax.swing.*;
import java.awt.*;

public class ReviewFeedbackDialog extends JDialog {

    public ReviewFeedbackDialog(JFrame parent) {
        super(parent, "Review Feedback", true);
        setSize(300, 200);
        setLayout(new GridLayout(4,2,10,10));

        JTextField id = new JTextField();
        JTextField rating = new JTextField();
        JTextField review = new JTextField();

        JButton submit = new JButton("Review");

        add(new JLabel("Feedback ID")); add(id);
        add(new JLabel("Rating")); add(rating);
        add(new JLabel("Review")); add(review);
        add(new JLabel()); add(submit);

        submit.addActionListener(e -> {
            new FeedbackDAO().reviewFeedback(
                    Integer.parseInt(id.getText()),
                    Integer.parseInt(rating.getText()),
                    review.getText()
            );
            JOptionPane.showMessageDialog(this, "Reviewed Successfully");
            dispose();
        });

        setLocationRelativeTo(parent);
        setVisible(true);
    }
}
