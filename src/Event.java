public class Event {
    private String name;
    private String type;
    private int dayIndex;
    private int startSlot;
    private int slots;

    public Event(String name, String type, int dayIndex, int startSlot, int slots) {
        this.name = name;
        this.type = type;
        this.dayIndex = dayIndex;
        this.startSlot = startSlot;
        this.slots = slots;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public int getDayIndex() {
        return dayIndex;
    }

    public int getStartSlot() {
        return startSlot;
    }

    public int getSlots() {
        return slots;
    }
}
