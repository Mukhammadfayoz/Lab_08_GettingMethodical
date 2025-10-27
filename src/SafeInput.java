import java.util.Scanner;
import java.util.regex.Pattern;;

public class SafeInput {

    public static String getNonZeroLenString(Scanner pipe, String prompt) {
        String retVal = "";
        do {
            System.out.print(prompt + ": ");
            retVal = pipe.nextLine();
        } while (retVal.length() == 0);
        return retVal;
    }

    public static int getInt(Scanner pipe, String prompt) {
        int retVal = 0;
        boolean valid = false;
        do {
            System.out.print(prompt + ": ");
            if (pipe.hasNextInt()) {
                retVal = pipe.nextInt();
                valid = true;
            } else {
                pipe.nextLine();
                System.out.println("You must enter an integer.");
            }
            pipe.nextLine(); // clear end of line
        } while (!valid);
        return retVal;
    }

    public static double getDouble(Scanner pipe, String prompt) {
        double retVal = 0;
        boolean valid = false;
        do {
            System.out.print(prompt + ": ");
            if (pipe.hasNextDouble()) {
                retVal = pipe.nextDouble();
                valid = true;
            } else {
                pipe.nextLine();
                System.out.println("You must enter a double.");
            }
            pipe.nextLine(); // clear end of line
        } while (!valid);
        return retVal;
    }

    public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        int retVal = 0;
        boolean valid = false;
        do {
            System.out.print(prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextInt()) {
                retVal = pipe.nextInt();
                if (retVal >= low && retVal <= high) {
                    valid = true;
                } else {
                    System.out.println("Number out of range.");
                }
            } else {
                pipe.nextLine();
                System.out.println("You must enter an integer.");
            }
            pipe.nextLine(); // clear end of line
        } while (!valid);
        return retVal;
    }

    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high) {
        double retVal = 0;
        boolean valid = false;
        do {
            System.out.print(prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextDouble()) {
                retVal = pipe.nextDouble();
                if (retVal >= low && retVal <= high) {
                    valid = true;
                } else {
                    System.out.println("Number out of range.");
                }
            } else {
                pipe.nextLine();
                System.out.println("You must enter a number.");
            }
            pipe.nextLine(); // clear end of line
        } while (!valid);
        return retVal;
    }

    public static boolean getYNConfirm(Scanner pipe, String prompt) {
        String resp;
        do {
            System.out.print(prompt + " [Y/N]: ");
            resp = pipe.nextLine().trim();
        } while (!resp.equalsIgnoreCase("Y") && !resp.equalsIgnoreCase("N"));
        return resp.equalsIgnoreCase("Y");
    }

    public static String getRegExString(Scanner pipe, String prompt, String regEx) {
        String resp;
        boolean valid = false;
        do {
            System.out.print(prompt + ": ");
            resp = pipe.nextLine();
            if (Pattern.matches(regEx, resp)) {
                valid = true;
            } else {
                System.out.println("Input does not match the pattern.");
            }
        } while (!valid);
        return resp;
    }

    public static void prettyHeader(String msg) {
        int width = 60;
        for (int i = 0; i < width; i++) System.out.print("*");
        System.out.println();
        int inner = width - 6;
        int len = msg.length();
        if (len > inner) len = inner;
        int spaces = inner - len;
        int left = spaces / 2;
        int right = spaces - left;
        System.out.print("***");
        for (int i = 0; i < left; i++) System.out.print(" ");
        System.out.print(msg.substring(0, len));
        for (int i = 0; i < right; i++) System.out.print(" ");
        System.out.println("***");
        for (int i = 0; i < width; i++) System.out.print("*");
        System.out.println();
    }
}