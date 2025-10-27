public class CtoFTableDisplay {
    public static void main(String[] args) {
        System.out.println("Celsius  Fahrenheit");
        for (int c = -100; c <= 100; c++) {
            double f = CtoF(c);
            System.out.println(c + "        " + f);
        }
    }
    public static double CtoF(double c) {
        return c * 9.0 / 5.0 + 32.0;
    }
}