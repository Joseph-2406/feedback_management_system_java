package ui;

import dao.FeedbackDAO;
import model.Feedback;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;

public class ViewFeedbackDialog extends JDialog {

    public ViewFeedbackDialog(JFrame parent) {
        super(parent, "View Feedback", true);
        setSize(600, 300);

        String[] cols = {"ID","Name","Email","Message","Rating","Review"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);

        ArrayList<Feedback> list = new FeedbackDAO().getAllFeedback();
        for (Feedback f : list) {
            model.addRow(new Object[]{
                    f.getId(), f.getName(), f.getEmail(),
                    f.getMessage(), f.getRating(), f.getReview()
            });
        }

        JTable table = new JTable(model);
        add(new JScrollPane(table));

        setLocationRelativeTo(parent);
        setVisible(true);
    }
}
