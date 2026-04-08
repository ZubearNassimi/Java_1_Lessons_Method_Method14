package Lessons.Method.Method14;

public class Method14 {
    public static double max(double a, double b) {
        double result;
        if (a > b)
            result = a;
        else
            result = b;

        return result;
    }

    public static int max(int a, int b) {
        if (a > b)
            return a;
        else
            return b;
    }

    public static char max(char a, char b) {
        return ((a > b) ? a : b);
    }

    public static double max(double a, double b, double c) {
        return max(max(a, b), c);
    }
}

