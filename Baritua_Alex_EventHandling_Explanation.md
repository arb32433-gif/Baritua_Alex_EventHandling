# Codebase Explanation: Baritua_Alex_EventHandling.java

This document provides a detailed breakdown of the event-driven Java AWT application implemented in [Baritua_Alex_EventHandling.java](file:///c:/Users/USER/Documents/Event%20Driven%20Programming/Baritua_Alex_EventHandling/Baritua_Alex_EventHandling.java).

The application is a GUI-based desktop program built using Java's **Abstract Window Toolkit (AWT)**. It prompt users to enter their name, greet them, and allow them to clear their input.

---

## 1. Class Structure & Entry Point

The class [Baritua_Alex_EventHandling](file:///c:/Users/USER/Documents/Event%20Driven%20Programming/Baritua_Alex_EventHandling/Baritua_Alex_EventHandling.java#L4) contains the entry point [main](file:///c:/Users/USER/Documents/Event%20Driven%20Programming/Baritua_Alex_EventHandling/Baritua_Alex_EventHandling.java#L6) method, which instantiates the components, establishes the layouts, binds listeners, and renders the user interface.

```java
public class Baritua_Alex_EventHandling {
    public static void main(String[] args) {
        // GUI Initialization and Event Handling
    }
}
```

---

## 2. Component Initialization

The following core AWT components are initialized inside the [main](file:///c:/Users/USER/Documents/Event%20Driven%20Programming/Baritua_Alex_EventHandling/Baritua_Alex_EventHandling.java#L6) method (see [lines 8-12](file:///c:/Users/USER/Documents/Event%20Driven%20Programming/Baritua_Alex_EventHandling/Baritua_Alex_EventHandling.java#L8-L12)):

- **`Frame`**: The top-level window container with the title `"Event Handling Demo"`.
- **`Label`**: Displays static instructions to the user (`"Enter your name:"`). It also acts as the dynamic display area for the greeting message.
- **`TextField`**: A single-line text input field, initialized with a width of 20 columns to accept user input.
- **`Button` (Greet)**: Triggers the greeting behavior.
- **`Button` (Clear)**: Resets the inputs and instructions.

---

## 3. UI Layout & Component Hierarchy

To maintain a clean and responsive interface, components are structured hierarchically using containers and layout managers (see [lines 14-28](file:///c:/Users/USER/Documents/Event%20Driven%20Programming/Baritua_Alex_EventHandling/Baritua_Alex_EventHandling.java#L14-L28)):

### Layout Configuration
1. **Frame Layout**: The main frame uses a `GridLayout(3, 1, 5, 5)`. This divides the window vertically into **3 rows** and **1 column** with a 5px horizontal and vertical gap between components.
2. **Sub-Panels**: Three separate `Panel` containers are created, each utilizing `FlowLayout(FlowLayout.CENTER)` (with custom gaps where appropriate) to align individual components. This keeps components from stretching to fill the entire row width.

```mermaid
graph TD
    Frame["Frame (GridLayout: 3 rows, 1 col)"] --> labelPanel["labelPanel (FlowLayout: Center)"]
    Frame --> inputPanel["inputPanel (FlowLayout: Center)"]
    Frame --> buttonPanel["buttonPanel (FlowLayout: Center, Gaps: 10px, 5px)"]
    
    labelPanel --> Label["Label ('Enter your name:')"]
    inputPanel --> TextField["TextField (20 columns)"]
    buttonPanel --> greetBtn["greetBtn Button ('Greet')"]
    buttonPanel --> clearBtn["clearBtn Button ('Clear')"]
```

---

## 4. Event Handling Logic

The application implements event handling through anonymous inner classes that implement event listener interfaces.

### A. Greet Button (`greetBtn`)
* **Event Source**: `greetBtn`
* **Listener**: `ActionListener` (see [lines 30-36](file:///c:/Users/USER/Documents/Event%20Driven%20Programming/Baritua_Alex_EventHandling/Baritua_Alex_EventHandling.java#L30-L36))
* **Action**:
  1. Retrieves the string entered in the text field using `textField.getText()`.
  2. Updates the label text using `label.setText("Hello, " + name + "! Welcome to Event Handling.")`.

```java
greetBtn.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        String name = textField.getText();
        label.setText("Hello, " + name + "! Welcome to Event Handling.");
    }
});
```

### B. Clear Button (`clearBtn`)
* **Event Source**: `clearBtn`
* **Listener**: `ActionListener` (see [lines 38-44](file:///c:/Users/USER/Documents/Event%20Driven%20Programming/Baritua_Alex_EventHandling/Baritua_Alex_EventHandling.java#L38-L44))
* **Action**:
  1. Resets the text input by calling `textField.setText("")`.
  2. Restores the instruction label to `"Enter your name:"`.

```java
clearBtn.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        textField.setText("");
        label.setText("Enter your name:");
    }
});
```

### C. Window Closing Event (`frame`)
By default, closing a standard AWT `Frame` does not terminate the underlying Java runtime process. A window adapter is added to ensure proper cleanup.
* **Event Source**: `frame`
* **Listener**: `WindowAdapter` overriding `windowClosing` (see [lines 46-51](file:///c:/Users/USER/Documents/Event%20Driven%20Programming/Baritua_Alex_EventHandling/Baritua_Alex_EventHandling.java#L46-L51))
* **Action**: Calls `System.exit(0)` to shut down the JVM cleanly.

```java
frame.addWindowListener(new WindowAdapter() {
    @Override
    public void windowClosing(WindowEvent e) {
        System.exit(0);
    }
});
```

---

## 5. Rendering & Window Display Settings

The final stage of the application configures and displays the GUI (see [lines 53-55](file:///c:/Users/USER/Documents/Event%20Driven%20Programming/Baritua_Alex_EventHandling/Baritua_Alex_EventHandling.java#L53-L55)):

- `frame.setSize(350, 180)`: Establishes a standard layout window size.
- `frame.setLocationRelativeTo(null)`: Centers the frame dynamically on the user's screen.
- `frame.setVisible(true)`: Makes the GUI visible to the user.
