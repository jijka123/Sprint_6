package timetable;

import coach.Coach;
import coach.CounterOfTrainings;
import time.DayOfWeek;
import time.TimeOfDay;

import java.util.*;

public class Timetable {
    private Map<DayOfWeek, TreeMap<TimeOfDay, List<TrainingSession>>> timetable = new HashMap<>();

    public void addNewTrainingSession(TrainingSession trainingSession) {
        DayOfWeek day = trainingSession.getDayOfWeek();
        TimeOfDay timeOfDay = trainingSession.getTimeOfDay();
        timetable.putIfAbsent(day, new TreeMap<>());
        TreeMap<TimeOfDay, List<TrainingSession>> linkOnMap = timetable.get(day);
        linkOnMap.putIfAbsent(timeOfDay, new ArrayList<>());
        linkOnMap.get(timeOfDay).add(trainingSession);

    }

    public List<TrainingSession> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        TreeMap<TimeOfDay, List<TrainingSession>> treeMap = timetable.get(dayOfWeek);
        if (treeMap == null) {
            return Collections.emptyList();
        }
        List<TrainingSession> trainingSessions = new ArrayList<>();
        for (List<TrainingSession> list : treeMap.values()) {
            trainingSessions.addAll(list);
        }
        return trainingSessions;
    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        if (timetable.get(dayOfWeek) == null) {
            return Collections.emptyList();
        }
        List<TrainingSession> sessions = timetable.get(dayOfWeek).get(timeOfDay);
        if (sessions == null) {
            return Collections.emptyList();
        }
        return new ArrayList<>(sessions);
    }

    public List<CounterOfTrainings> getCountByCoaches() {
        HashMap<Coach, Integer> top = new HashMap<>();
        for (TreeMap<TimeOfDay, List<TrainingSession>> treeMap: timetable.values()) {
            for (List<TrainingSession> list : treeMap.values()) {
                for (TrainingSession session : list) {
                    Coach coach = session.getCoach();
                    top.put(coach, top.getOrDefault(coach, 0) + 1);
                }
            }
        }
        List<CounterOfTrainings> counterOfTrainings = new ArrayList<>();
        for (Map.Entry<Coach, Integer> entry : top.entrySet()) {
            counterOfTrainings.add(new CounterOfTrainings(entry.getKey(), entry.getValue()));
        }
        counterOfTrainings.sort(comparator);
        return counterOfTrainings;
    }

    Comparator<CounterOfTrainings> comparator = new Comparator<>() {
        @Override
        public int compare(CounterOfTrainings o1, CounterOfTrainings o2) {
            return Integer.compare(o2.getCount(), o1.getCount());
        }
    };
}
