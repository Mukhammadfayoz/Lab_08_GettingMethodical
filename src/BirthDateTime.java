import java.util.Scanner;

public class BirthDateTime {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int year = SafeInput.getRangedInt(in, "Enter birth year", 1950, 2015);
        int month = SafeInput.getRangedInt(in, "Enter birth month", 1, 12);

        int maxDay;
        if (month == 4 || month == 6 || month == 9 || month == 11) {
            maxDay = 30;
        } else if (month == 2) {
            maxDay = 29;
        } else {
            maxDay = 31;
        }

        int day = SafeInput.getRangedInt(in, "Enter birth day", 1, maxDay);
        int hour = SafeInput.getRangedInt(in, "Enter birth hour", 1, 24);
        int minute = SafeInput.getRangedInt(in, "Enter birth minute", 1, 59);

        System.out.println("You were born on " + year + "-" + month + "-" + day + " at " + hour + ":" + minute);
    }
}