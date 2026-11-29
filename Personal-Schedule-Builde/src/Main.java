import java.util.ArrayList;
import java.util.List;
public class Main {
    public static void main(String[] args) {
        //WHOLE SCHEDULE
        System.out.println("Personal Schedule Builder");
        System.out.println("Schedule uses military time format (EX: 13:00 is 1:00 PM) and abbreviated days (EX: Monday as mon)");
        System.out.println();

        ArrayList<Event> events = collectEvents();

        System.out.println("You entered " + events.size() + " event(s)");

        }


    //GETS CLASSES, CLUBS, EXAMS
    private static ArrayList<Event> collectEvents() {
        ArrayList<Event> events = new ArrayList<>();
        while (Input.askYesNo("Are you adding a class, club, or exam? ")) {
            int kind = Input.askChoice("Input type as class = 1, club = 2, or exam = 3", 1, 3);

            String type = "";
            if (kind == 1) {
                type = "class";
            }
            if (kind == 2) {
                type = "club";
            }
            if (kind == 3) {
                type = "exam";
            }
            String name = Input.askText("What is the name of this event? ");

            //INPUT TIME/DAY FOR CLASSES AND EXAMS
            ArrayList<Integer> days = new ArrayList<>();
            if (kind == 3) {
                days.add(Input.askDay("What day is it? "));
            } else {
                days = Input.askDays("Which days does it meet? ");
            }

            int start = Input.askStartSlot("When does it start? ");
            int slots = Input.askHoursAsSlots("How many hours is it? ");

            for (int d : days) {
                events.add(new Event(name, type, d, start, slots));
            }
            System.out.println("Added " + name);
        }
        return events;
    }
}
