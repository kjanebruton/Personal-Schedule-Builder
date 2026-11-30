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

    //PLACE HOMEWORK IN FREE SLOTS
    public ArrayList<String> placeHomework(ArrayList<Homework> homework) {
        ArrayList<String> warnings = new ArrayList<>();
        //COPY "homework" TO SORT AND EDIT FREELY
        ArrayList<Homework> copy = new ArrayList<>();
        for (Homework h : homework) {
            copy.add(h);
        }

        //SORT COPY BY DUE DATE ORDER
        for (int i = 0; i < copy.size() - 1; i++) {
            int earliest = i;
            for (int j = i + 1; j < copy.size(); j++) {
                if (copy.get(j).getDueDay() < copy.get(earliest).getDueDay()) {
                    earliest = j;
                }
            }
            Homework temp = copy.get(i);
            copy.set(i, copy.get(earliest));
            copy.set(earliest, temp);
        }
        for (Homework h : copy) {
            Block block = new Block("Do " + h.getName(), "homework");
            int remaining = h.getTimeNeeded();

            //LOOK FOR OPEN TIME BEFORE DUE DAY
            for (int d = 0; d <= h.getDueDay(); d++) {
                for (int s = 0; s < Day.slots; s++) {
                    if (remaining > 0) {
                        if (week[d].isFree(s)) {
                            week[d].placeBlock(s, block);
                            remaining--;
                        }
                    }
                }
            }
            if (remaining > 0) {
                warnings.add("You don't have enough free time for " + h.getName() + " before " + Day.days[h.getDueDay()]);
            }
        }
        return warnings;
    }
}
