package ui;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    public MainFrame() {
        setTitle("Feedback Management System");
        setSize(400, 350);
        setLayout(new GridLayout(5,1,10,10));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JButton add = new JButton("Add Feedback");
        JButton view = new JButton("View Feedback");
        JButton review = new JButton("Review Feedback");
        JButton update = new JButton("Update Feedback");
        JButton delete = new JButton("Delete Feedback");

        add(add); add(view); add(review); add(update); add(delete);

        add.addActionListener(e -> new AddFeedbackDialog(this));
        view.addActionListener(e -> new ViewFeedbackDialog(this));
        review.addActionListener(e -> new ReviewFeedbackDialog(this));
        update.addActionListener(e -> new UpdateFeedbackDialog(this));
        delete.addActionListener(e -> new DeleteFeedbackDialog(this));

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
