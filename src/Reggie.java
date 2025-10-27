import java.util.Scanner;

public class Reggie {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String ssn = SafeInput.getRegExString(in, "Enter SSN (ddd-dd-dddd)", "^\\d{3}-\\d{2}-\\d{4}$");
        System.out.println("SSN: " + ssn);
        String mnum = SafeInput.getRegExString(in, "Enter UC M number (M#####)", "^(M|m)\\d{5}$");
        System.out.println("M number: " + mnum);
        String menu = SafeInput.getRegExString(in, "Enter menu choice [O,S,V,Q]", "^[OoSsVvQq]$");
        System.out.println("Choice: " + menu);
    }
}