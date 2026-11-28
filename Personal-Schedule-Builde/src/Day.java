public class Day {
    //ONE DAY, SPLIT INTO 30 MIN BLOCKS
    public static String[] days = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
    //DAY STARTS AT 8 AM AND ENDS AT 10 PM, USING MILITARY TIME
    public static int startHour = 8;
    public static int endHour = 22;
    public static int slotMinutes = 30;
    public static int slots = (endHour - startHour) * 60/ slotMinutes;

    private String name;
    private Block[] schedule = new Block[slots];

    public Day(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
    //NULL BLOCK MEANS FREE TIME
    public boolean isFree(int slot) {
        return schedule[slot] == null;
    }

    public Block getSlot(int slot) {
        return schedule[slot];
    }

    public void placeBlock(int slot, Block block) {
        schedule[slot] = block;
    }

    //BUILDS WEEK
    public static Day[] newWeek() {
        Day[] week = new Day[days.length];
        for (int i = 0; i < week.length; i++) {
            week[i] = new Day(days[i]);
        }
        return week;
    }

    //TURNS TIMES LIKE 12:30 INTO A SLOT
    public static int slotForTime (int hour, int minute) {
        if (hour < startHour || hour >= endHour) {
            return -1;
        }

        if (minute < 0 || minute >= 60 || minute % slotMinutes != 0) {
            return -1;
        }

        return ((hour - startHour) * 60 + minute) / slotMinutes;
    }
    //TURNS SLOT INTO TIME LIKE "12:30"
    public static String slotLabel(int slot) {
        int minutes = startHour * 60 + slot * slotMinutes;
        //FORMATS TO NUM:NUM
        return String.format("%02d:%02d", minutes / 60, minutes % 60);
    }

    //MATCHES DAY VARIANTS (mon, Monday, etc) TO 0-6
    public static int indexOfDay(String text) {
        if (text.length() < 3) {
            return -1;
        }

        for (int i = 0; i < days.length; i++) {
            if (text.length() <= days[i].length() && days[i].substring(0, text.length()).equalsIgnoreCase(text)) {
                return i;
            }
        }
        return -1;
    }

}
