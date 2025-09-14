import javax.swing.JOptionPane;

public class Module_2_Individual_Project_DanielNjaka {

    // Variables for rectangle
    public static double length, width, rectangleArea;

    // Variables for circle
    public static double radius, circleArea;

    public static void main(String[] args) {
        // Menu to choose shape
        String[] options = {"Rectangle", "Circle"};
        int choice = JOptionPane.showOptionDialog(
            null,
            "Choose a shape to calculate area:",
            "Area Calculator",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.INFORMATION_MESSAGE,
            null,
            options,
            options[0]
        );

        if (choice == 0) {
            getRectangleInputs();
            calculateRectangleArea();
            displayRectangleArea();
        } else if (choice == 1) {
            getCircleInput();
            calculateCircleArea();
            displayCircleArea();
        } else {
            JOptionPane.showMessageDialog(null, "No option selected. Exiting program.");
        }
    }

    // Rectangle Methods
    public static void getRectangleInputs() {
        length = Double.parseDouble(JOptionPane.showInputDialog("Enter the length of the rectangle:"));
        width = Double.parseDouble(JOptionPane.showInputDialog("Enter the width of the rectangle:"));
    }

    public static void calculateRectangleArea() {
        rectangleArea = length * width;
    }

    public static void displayRectangleArea() {
        JOptionPane.showMessageDialog(null, "The area of the rectangle is: " + rectangleArea);
    }

    // Circle Methods
    public static void getCircleInput() {
        radius = Double.parseDouble(JOptionPane.showInputDialog("Enter the radius of the circle:"));
    }

    public static void calculateCircleArea() {
        circleArea = Math.PI * radius * radius;
    }

    public static void displayCircleArea() {
        JOptionPane.showMessageDialog(null, "The area of the circle is: " + circleArea);
    }
}

