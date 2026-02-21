       
import java.util.*;

public class PolynomialSolver {

    // Convert value from given base to decimal
    static int toDecimal(String value, int base) {
        return Integer.parseInt(value, base);
    }

    public static void main(String[] args) {

        // Given points after decoding
        int x1 = 1, y1 = toDecimal("4", 10);
        int x2 = 2, y2 = toDecimal("111", 2);
        int x3 = 3, y3 = toDecimal("12", 10);

        // Solving:
        // ax^2 + bx + c = y

        int a = (y3 - y2) - (y2 - y1);
        int b = (y2 - y1) - 3 * a;
        int c = y1 - a - b;

        System.out.println("Polynomial:");
        System.out.println("f(x) = " + a + "x^2 + " + b + "x + " + c);
    }
}