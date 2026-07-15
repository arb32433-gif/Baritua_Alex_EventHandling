import java.awt.*;
import java.awt.event.*;

public class Baritua_Alex_EventHandling {

    public static void main(String[] args) {

        Frame frame         = new Frame("Event Handling Demo");
        Label label         = new Label("Enter your name:");
        TextField textField = new TextField(20);
        Button greetBtn     = new Button("Greet");
        Button clearBtn     = new Button("Clear");

        frame.setLayout(new GridLayout(3, 1, 5, 5));

        Panel labelPanel = new Panel(new FlowLayout(FlowLayout.CENTER));
        labelPanel.add(label);

        Panel inputPanel = new Panel(new FlowLayout(FlowLayout.CENTER));
        inputPanel.add(textField);

        Panel buttonPanel = new Panel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        buttonPanel.add(greetBtn);
        buttonPanel.add(clearBtn);

        frame.add(labelPanel);
        frame.add(inputPanel);
        frame.add(buttonPanel);

        greetBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = textField.getText();
                label.setText("Hello, " + name + "! Welcome to Event Handling.");
            }
        });

        clearBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textField.setText("");
                label.setText("Enter your name:");
            }
        });

        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        frame.setSize(350, 180);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
