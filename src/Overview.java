import java.util.ArrayList;
public class Overview {
    //PRINTS FULL SCHEDULE WITH ANY WARNINGS
    public void displaySchedule(Day[] week, ArrayList<String> warnings) {
        System.out.println();
        System.out.println("Here is your schedule for this week!");

        for (Day day : week) {
            System.out.println();
            System.out.println(day.getName());

            boolean slotsAdded = false;
            for (int s = 0; s < Day.slots; s++) {
                if (!day.isFree(s)) {
                    System.out.println(Day.slotLabel(s) + " " + day.getSlot(s).getLabel());
                    slotsAdded = true;
                }
            }

            if (!slotsAdded) {
                System.out.println("Nothing scheduled");
            }
        }
        if (warnings.size() > 0) {
            System.out.println();
            System.out.println("Warnings: ");
            for (String w : warnings) {
                System.out.println(w);
            }
        }
    }
}
