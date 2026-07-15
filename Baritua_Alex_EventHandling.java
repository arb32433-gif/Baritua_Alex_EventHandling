import java.awt.*;
import java.awt.event.*;

public class Baritua_Alex_EventHandling {

    public static void main(String[] args) {

        // ── Components ────────────────────────────────────────────────────────
        Frame  frame     = new Frame("Event Handling Demo");
        Label  label     = new Label("Enter your name:");
        TextField textField = new TextField(20);
        Button greetBtn  = new Button("Greet");
        Button clearBtn  = new Button("Clear");

        // ── Layout ────────────────────────────────────────────────────────────
        // Use a vertical arrangement: Label → TextField → Button row
        frame.setLayout(new GridLayout(3, 1, 5, 5));

        // Row 1 – Label (centred in its own panel)
        Panel labelPanel = new Panel(new FlowLayout(FlowLayout.CENTER));
        labelPanel.add(label);

        // Row 2 – TextField
        Panel inputPanel = new Panel(new FlowLayout(FlowLayout.CENTER));
        inputPanel.add(textField);

        // Row 3 – Greet & Clear buttons side-by-side
        Panel buttonPanel = new Panel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        buttonPanel.add(greetBtn);
        buttonPanel.add(clearBtn);

        frame.add(labelPanel);
        frame.add(inputPanel);
        frame.add(buttonPanel);

        // ── Event: Greet Button ───────────────────────────────────────────────
        greetBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = textField.getText();
                label.setText("Hello, " + name + "! Welcome to Event Handling.");
            }
        });

        // ── Event: Clear Button ───────────────────────────────────────────────
        clearBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textField.setText("");
                label.setText("Enter your name:");
            }
        });

        // ── Event: Window Close (X button) ────────────────────────────────────
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        // ── Frame Display ─────────────────────────────────────────────────────
        frame.setSize(350, 180);
        frame.setLocationRelativeTo(null); // centre on screen
        frame.setVisible(true);
    }
}
