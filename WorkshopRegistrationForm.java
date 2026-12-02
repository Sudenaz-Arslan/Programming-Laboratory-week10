
package lab10;
import javax.swing.*;
import java.awt.*;

public class WorkshopRegistrationForm {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Workshop registration");

        String[] workshops = {"Robotics - 150 TL", "Design - 100 TL", "Coding - 120 TL"};
        String[] names = {"Robotics", "Design", "Coding"};
        int[] prices = {150, 100, 120};

        JTextField nameField = new JTextField(15);
        JComboBox<String> workshopBox = new JComboBox<>(workshops);
        workshopBox.setSelectedIndex(-1);

        JRadioButton morning = new JRadioButton("Morning");
        JRadioButton afternoon = new JRadioButton("Afternoon");
        ButtonGroup sessionGroup = new ButtonGroup();
        sessionGroup.add(morning);
        sessionGroup.add(afternoon);

        JCheckBox kitBox = new JCheckBox("Materials kit (+30 TL)");
        JLabel totalLabel = new JLabel("0 TL");
        JLabel warning = new JLabel(" ");

        JTextArea summary = new JTextArea(6, 22);
        summary.setEditable(false);

        JButton confirmBtn = new JButton("Confirm");
        JButton clearBtn = new JButton("Clear");

        workshopBox.addItemListener(e -> {
            int index = workshopBox.getSelectedIndex();
            if (index == -1) {
                totalLabel.setText("0 TL");
            } else if (kitBox.isSelected()) {
                totalLabel.setText((prices[index] + 30) + " TL");
            } else {
                totalLabel.setText(prices[index] + " TL");
            }
        });

        kitBox.addItemListener(e -> {
            int index = workshopBox.getSelectedIndex();
            if (index == -1) {
                totalLabel.setText("0 TL");
            } else if (kitBox.isSelected()) {
                totalLabel.setText((prices[index] + 30) + " TL");
            } else {
                totalLabel.setText(prices[index] + " TL");
            }
        });

        confirmBtn.addActionListener(e -> {
            String name = nameField.getText().trim();

            if (name.isEmpty()) {
                warning.setText("Enter a name.");
                return;
            }
            if (workshopBox.getSelectedIndex() == -1) {
                warning.setText("Select a workshop.");
                return;
            }
            if (!morning.isSelected() && !afternoon.isSelected()) {
                warning.setText("Select a session.");
                return;
            }

            warning.setText(" ");

            String session = morning.isSelected() ? "Morning" : "Afternoon";
            String kit = kitBox.isSelected() ? "Yes" : "No";

            summary.setText("Name: " + name + "\n"
                    + "Workshop: " + names[workshopBox.getSelectedIndex()] + "\n"
                    + "Session: " + session + "\n"
                    + "Materials kit: " + kit + "\n"
                    + "Total fee: " + totalLabel.getText());
        });

        clearBtn.addActionListener(e -> {
            nameField.setText("");
            workshopBox.setSelectedIndex(-1);
            sessionGroup.clearSelection();
            kitBox.setSelected(false);
            warning.setText(" ");
            summary.setText("");
            totalLabel.setText("0 TL");
        });

        JPanel leftFields = new JPanel(new GridLayout(4, 1));
        leftFields.add(new JLabel("Participant name"));
        leftFields.add(nameField);
        leftFields.add(new JLabel("Workshop"));
        leftFields.add(workshopBox);

        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.add(leftFields, BorderLayout.NORTH);

        JPanel sessionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        sessionPanel.add(morning);
        sessionPanel.add(afternoon);

        JPanel totalPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        totalPanel.add(new JLabel("Total fee"));
        totalPanel.add(totalLabel);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.add(confirmBtn);
        buttonPanel.add(clearBtn);

        JPanel middlePanel = new JPanel(new GridLayout(6, 1));
        middlePanel.add(new JLabel("Session"));
        middlePanel.add(sessionPanel);
        middlePanel.add(new JLabel("Optional materials"));
        middlePanel.add(kitBox);
        middlePanel.add(totalPanel);
        middlePanel.add(buttonPanel);

        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.add(new JLabel("Registration summary"), BorderLayout.NORTH);
        rightPanel.add(new JScrollPane(summary), BorderLayout.CENTER);

        JPanel mainPanel = new JPanel(new GridLayout(1, 3));
        mainPanel.add(leftPanel);
        mainPanel.add(middlePanel);
        mainPanel.add(rightPanel);

        JLabel title = new JLabel("Workshop registration");
        title.setFont(new Font("Arial", Font.BOLD, 18));

        frame.add(title, BorderLayout.NORTH);
        frame.add(mainPanel, BorderLayout.CENTER);
        frame.add(warning, BorderLayout.SOUTH);

        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}