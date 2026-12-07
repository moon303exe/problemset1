package problemset;

import java.util.Map;
import java.util.Scanner;
import java.util.Set;

/**
 * Second-degree polynomial solver: a*x^2 + b*x + c (a, b, c are initially zero).
 * Commands are read line by line from the standard input:
 * CHANGE a TO 2.3, REMOVE b, INCREASE c BY 2.1, PRINT, DISCRIMINANT,
 * NUMBER_OF_DIFFERENT_ROOTS, SOLVE, EXIT.
 * Only static methods, each of them at most 7-8 lines long.
 */
public class Polynomial {

    static final double EPS = 1e-12;
    static final double[] coef = new double[3];
    static final Set<String> MODIFIERS = Set.of("CHANGE", "REMOVE", "INCREASE");
    static final Map<String, Runnable> QUERIES = Map.of(
            "PRINT", Polynomial::printPolynomial,
            "DISCRIMINANT", Polynomial::printDiscriminant,
            "NUMBER_OF_DIFFERENT_ROOTS", Polynomial::printNumberOfRoots,
            "NUMBER_OF_DIFFFERENT_ROOTS", Polynomial::printNumberOfRoots,
            "SOLVE", Polynomial::solve);

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        boolean running = true;
        while (running && in.hasNextLine()) running = execute(in.nextLine());
    }

    /** Executes one command line; returns false if the program must stop (EXIT). */
    static boolean execute(String line) {
        String[] words = line.trim().split("\\s+");
        words[0] = words[0].toUpperCase();
        if (words[0].equals("EXIT")) return false;
        runCommand(words);
        return true;
    }

    /** Decides if the command changes the polynomial or asks something about it. */
    static void runCommand(String[] words) {
        if (QUERIES.containsKey(words[0])) QUERIES.get(words[0]).run();
        else if (MODIFIERS.contains(words[0])) modify(words);
        else System.out.println("Unknown command: " + String.join(" ", words));
    }

    /** CHANGE / REMOVE / INCREASE: changes one coefficient (a, b or c). */
    static void modify(String[] words) {
        try {
            int index = coefIndex(words[1]);
            coef[index] = newValue(words, coef[index]);
        } catch (RuntimeException e) {
            System.out.println("Invalid command: " + String.join(" ", words));
        }
    }

    /** Index of the coefficient: a = 0, b = 1, c = 2. */
    static int coefIndex(String name) {
        int index = "abc".indexOf(name.toLowerCase());
        if (name.length() != 1 || index < 0) throw new IllegalArgumentException(name);
        return index;
    }

    /** The new value of a coefficient after CHANGE, REMOVE or INCREASE. */
    static double newValue(String[] words, double old) {
        return switch (words[0]) {
            case "CHANGE" -> Double.parseDouble(words[3]);
            case "REMOVE" -> 0.0;
            default -> old + Double.parseDouble(words[3]);
        };
    }

    /** Number without floating point noise (4.3999999999999995 becomes 4.4). */
    static String num(double value) {
        return String.valueOf(Math.round(value * 1e9) / 1e9);
    }

    /** Sign and absolute value, e.g. "+2.1" or "-1.5". */
    static String signed(double value) {
        return (value < 0 ? "-" : "+") + num(Math.abs(value));
    }

    /** The polynomial as text, e.g. 2.3*x^2+0.0*x+2.1 */
    static String format() {
        return num(coef[0]) + "*x^2" + signed(coef[1]) + "*x" + signed(coef[2]);
    }

    static void printPolynomial() {
        System.out.println(format());
    }

    /** b^2 - 4ac */
    static double discriminant() {
        return coef[1] * coef[1] - 4 * coef[0] * coef[2];
    }

    static void printDiscriminant() {
        System.out.println(num(discriminant()));
    }

    /** Number of different real roots: "0", "1", "2" or "infinite" (0 = 0). */
    static String numberOfRoots() {
        if (coef[0] == 0) return linearRoots();
        double d = discriminant();
        return Math.abs(d) < EPS ? "1" : d > 0 ? "2" : "0";
    }

    /** Number of roots if a is zero (the polynomial is not second-degree). */
    static String linearRoots() {
        if (coef[1] != 0) return "1";
        return coef[2] == 0 ? "infinite" : "0";
    }

    static void printNumberOfRoots() {
        System.out.println(numberOfRoots());
    }

    /** SOLVE: prints the real roots. */
    static void solve() {
        String count = numberOfRoots();
        if (count.equals("infinite")) System.out.println("Every x is a solution");
        else if (count.equals("0")) System.out.println("No real roots");
        else System.out.println("Roots: " + roots(count));
    }

    /** The real roots as text (one or two numbers). */
    static String roots(String count) {
        if (coef[0] == 0) return num(-coef[2] / coef[1]);
        double sq = Math.sqrt(Math.max(discriminant(), 0));
        double x1 = (-coef[1] + sq) / (2 * coef[0]);
        double x2 = (-coef[1] - sq) / (2 * coef[0]);
        return count.equals("1") ? num(x1) : num(x1) + ", " + num(x2);
    }
}
