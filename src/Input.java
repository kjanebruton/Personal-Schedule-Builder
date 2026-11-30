import java.util.ArrayList;
import java.util.Scanner;

public class Input {
    private static Scanner in = new Scanner(System.in);

    public static String askText(String prompt) {
        while (true) {
            System.out.println(prompt + " ");
            String s = in.nextLine();
            for (int i = 0; i < s.length(); i++) {
                if (s.charAt(i) != ' ') {
                    return s;
                }
            }
            System.out.println("Please type something");
        }
    }

    public static boolean askYesNo(String prompt) {
        while (true) {
            String s = askText(prompt + " (y/n): ").toLowerCase();

            if (s.equals("y") || s.equals("yes")) {
                return true;
            }

            if (s.equals("n") || s.equals("no")) {
                return false;
            }
            System.out.println("Please answer y, yes, n, or no");
        }
    }

    //CHOICES WILL BE 1 2 OR 3 FOR TYPE OF ACTIVITY
    public static int askChoice(String prompt, int min, int max) {
        while (true) {
            String s = askText(prompt);
            try {
                int n = Integer.parseInt(s);
                if (n >= min && n <= max) {
                    return n;
                }
            } catch (NumberFormatException e) {

            }
            System.out.println("Please enter a number from " + min + " to " + max);
        }
    }
    public static int askHoursAsSlots(String prompt) {
        while (true) {
            String s = askText(prompt);
            try {
                double hours = Double.parseDouble(s);
                if (hours > 0 && hours <= 12) {
                    double exact = hours * 60.0 / Day.slotMinutes;
                    int wholeSlots = (int) exact;
                    //ROUND UP LEFTOVER TIME IN SLOT
                    if (wholeSlots < exact) {
                        wholeSlots++;
                    }
                    return wholeSlots;
                }
            }  catch (NumberFormatException e) {

            }
            System.out.println("Enter hours between 0.5 and 12 (like 1 or 1.5)");
        }
    }

    public static int askStartSlot(String prompt) {
        while (true) {
            String s = askText(prompt + " (Format in HH:MM, ex: 12:30): ");
            String[] parts = s.split(":");
            try {
                if (parts.length == 2) {
                   int slot = Day.slotForTime(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]));
                   if (slot >= 0) {
                       return slot;
                   }
                }
            }  catch (NumberFormatException e) {

            }
            System.out.println("Use a time between " + Day.startHour + ":00 and " + (Day.endHour - 1) + ":30");
        }
    }

    public static int askDay(String prompt) {
        while (true) {
            int d = Day.indexOfDay(askText(prompt + " (Ex: mon): "));
            if (d >= 0) {
                return d;
            }
            System.out.println("Please type a day (Ex: mon, Tuesday)");
        }
    }

    public static ArrayList<Integer> askDays(String prompt) {
        while (true) {
            String s = askText(prompt + " (Ex: mon,wed,fri): ");
            ArrayList<Integer> days = new ArrayList<>();
            boolean ok = true;

            for (String part : s.split(",")) {
                int d = Day.indexOfDay(part);
                if (d < 0 || days.contains(d)) {
                    ok = false;
                    break;
                }
                days.add(d);
            }
            if (ok == true) {
                return days;
            }
            System.out.println("Use day names seperated by commas, no repeats");
        }
    }
}
