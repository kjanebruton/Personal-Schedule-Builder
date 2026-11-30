import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        //WHOLE SCHEDULE
        System.out.println("Personal Schedule Builder");
        System.out.println("Schedule uses military time format (EX: 13:00 is 1:00 PM) and abbreviated days (EX: Monday as mon)");
        System.out.println();

        ArrayList<Event> events = collectEvents();
        ArrayList<Homework> homework = collectHomework();
        //BUILD AND FILL WEEK
        Day[] week = Day.newWeek();
        Scheduler scheduler = new Scheduler(week);

        //WARNINGS
        ArrayList<String> warnings = new ArrayList<>();
        ArrayList<String> eventWarnings = scheduler.placeEvents(events);
        for (String w : eventWarnings) {
            warnings.add(w);
        }
        ArrayList<String> hwWarnings = scheduler.placeHomework(homework);
        for (String w: hwWarnings) {
            warnings.add(w);
        }
        Overview view = new Overview();
        view.displaySchedule(week, warnings);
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

    private static ArrayList<Homework> collectHomework() {
        ArrayList<Homework> hw = new ArrayList<>();
        while (Input.askYesNo("Are you adding homework or a study session?")) {
            String name = Input.askText("What is it called?");
            int slots = Input.askHoursAsSlots("How many hours will it take?");
            int due = Input.askDay("What day is it due?");
            hw.add(new Homework(name, slots, due));
            System.out.println("Added " + name);
        }
        return hw;
    }
}
