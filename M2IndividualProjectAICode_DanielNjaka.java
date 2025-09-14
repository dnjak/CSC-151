import javax.swing.JOptionPane;

public class RectangleAreaCalculator {

    // Variables
    public static double length, width, area;

    public static void main(String[] args) {
        // Get user inputs
        getLength();
        getWidth();
        // Calculate and display area
        calculateArea();
        displayArea();
    }

    public static void getLength() {
        length = Double.parseDouble(
            JOptionPane.showInputDialog("Enter the length of the rectangle:")
        );
    }

    public static void getWidth() {
        width = Double.parseDouble(
            JOptionPane.showInputDialog("Enter the width of the rectangle:")
        );
    }

    public static void calculateArea() {
        area = length * width;
    }

    public static void displayArea() {
        JOptionPane.showMessageDialog(
            null,
            "The area of the rectangle is: " + area
        );
    }
}


