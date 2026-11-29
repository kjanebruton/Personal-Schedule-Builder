public class Homework {
    //GIVES HOMEWORK AND STUDY SESSIONS TIME BEFORE DUE DATE
    private String name;
    private int timeNeeded;
    private int dueDay;

    public Homework(String name, int timeNeeded, int dueDay) {
        this.name = name;
        this.timeNeeded = timeNeeded;
        this.dueDay = dueDay;
    }

    public String getName() {
        return name;
    }
    public int getTimeNeeded() {
        return timeNeeded;
    }
    public int getDueDay() {
        return dueDay;
    }
}
