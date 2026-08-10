package coach;

public class CounterOfTrainings {
    private final Coach coach;
    private final int count;

    public CounterOfTrainings (Coach coach, int count) {
        this.coach = coach;
        this.count = count;
    }

    public int getCount() {
        return count;
    }

    public Coach getCoach() {
        return coach;
    }
}
