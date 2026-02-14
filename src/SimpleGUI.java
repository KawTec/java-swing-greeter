import javax.swing.*;

public class SimpleGUI {
    public static void main(String[] args) {

        // Create a new window (JFrame)
        JFrame frame = new JFrame("My First GUI");
        frame.setSize(330, 150);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        JTextField textField = new JTextField();
        textField.setBounds(30, 30, 200, 25);

        JButton button = new JButton("Greet");
        button.setBounds(250, 30, 80, 25);

        JLabel label = new JLabel("Hello!");
        label.setBounds(40, 50, 250, 40);

        frame.add(textField);
        frame.add(button);
        frame.add(label);

        frame.setVisible(true);

        button.addActionListener(e -> {
            String name = textField.getText();
            label.setText("Hello " + name + "!");
        });
    }
}