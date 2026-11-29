import java.util.ArrayList;
public class Scheduler {
    private Day[] week;
    public Scheduler(Day[] week) {
        this.week = week;
    }
    //PLACES CLASSES, CLUBS, EXAMS AND RETURNS WARNING FOR ANYTHING THAT DOESNT FIT
    public ArrayList<String> placeEvents(ArrayList<Event> events) {
        ArrayList<String> warnings = new ArrayList<>();

        for (Event e : events) {
            Day day = week[e.getDayIndex()];

            //CHECK TIME SLOT IS FREE
            boolean fits = e.getStartSlot() + e.getSlots() <= Day.slots;
            if (fits) {
                for (int i = 0; i < e.getSlots(); i++) {
                    if (!day.isFree(e.getStartSlot() + i)) {
                        fits = false;
                        break;
                    }
                }
            }
                if (!fits) {
                    warnings.add("Could not place " + e.getName() + " on " + day.getName() + " at " + Day.slotLabel(e.getStartSlot()) + " (It either overlaps something else or runs past " + Day.endHour + ":00)");
                } else {
                    String label;
                    if (e.getType().equals(("exam"))) {
                        label = "Exam: " + e.getName();
                    } else {
                        label = "Go to " + e.getName();
                    }
                    //MAKES BLOCK FOR ACTIVITY
                    Block block = new Block(label, e.getType());
                    for (int i = 0; i < e.getSlots(); i++) {
                        day.placeBlock(e.getStartSlot() + i, block);
                        }
                    }
                }

            return warnings;
    }
}
