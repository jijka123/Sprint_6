package test;

import coach.*;
import timetable.*;
import group.*;
import time.*;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.List;

public class TimetableTest {

    @Test
    void testGetTrainingSessionsForDaySingleSession() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        //Проверить, что за понедельник вернулось одно занятие
        Assertions.assertEquals(1, timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).size());
        //Проверить, что за вторник не вернулось занятий
        Assertions.assertEquals(0, timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY).size());
    }

    @Test
    void testGetTrainingSessionsForDayMultipleSessions() {
        Timetable timetable = new Timetable();

        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        Group groupAdult = new Group("Акробатика для взрослых", Age.ADULT, 90);
        TrainingSession thursdayAdultTrainingSession = new TrainingSession(groupAdult, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(20, 0));

        timetable.addNewTrainingSession(thursdayAdultTrainingSession);

        Group groupChild = new Group("Акробатика для детей", Age.CHILD, 60);
        TrainingSession mondayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession thursdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(13, 0));
        TrainingSession saturdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.SATURDAY, new TimeOfDay(10, 0));

        timetable.addNewTrainingSession(mondayChildTrainingSession);
        timetable.addNewTrainingSession(thursdayChildTrainingSession);
        timetable.addNewTrainingSession(saturdayChildTrainingSession);

        // Проверить, что за понедельник вернулось одно занятие
        Assertions.assertEquals(1, timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).size());
        // Проверить, что за четверг вернулось два занятия в правильном порядке: сначала в 13:00, потом в 20:00
        Assertions.assertEquals(new TimeOfDay(13, 0), timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY).getFirst().getTimeOfDay());
        Assertions.assertEquals(new TimeOfDay(20, 0), timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY).getLast().getTimeOfDay());
        Assertions.assertEquals(2, timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY).size());
        // Проверить, что за вторник не вернулось занятий
        Assertions.assertEquals(0, timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY).size());
    }

    @Test
    void testGetTrainingSessionsForDayAndTime() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        //Проверить, что за понедельник в 13:00 вернулось одно занятие
        Assertions.assertEquals(1, timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(13, 0)).size());
        //Проверить, что за понедельник в 14:00 не вернулось занятий
        Assertions.assertEquals(0, timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(14, 0)).size());
    }

    // мой тест n1: проверка существования двух тренировок на одно и то же время для одного тренера
    @Test
    void testTwoTrainingsInOneTime() {

        Timetable timetable = new Timetable();
        Group group1 = new Group("Тренировкоо плавоньее", Age.ADULT, 60);
        Group group2 = new Group("Тренировкооооо купаниеее", Age.ADULT, 60);
        Coach coach = new Coach("Adult", "Swim", "Trainer");
        TrainingSession trainingSession1 = new TrainingSession(group1, coach, DayOfWeek.MONDAY, new TimeOfDay(1, 0));
        TrainingSession trainingSession2 = new TrainingSession(group2, coach, DayOfWeek.MONDAY, new TimeOfDay(1, 0));
        timetable.addNewTrainingSession(trainingSession1);
        timetable.addNewTrainingSession(trainingSession2);

        Assertions.assertEquals(2, timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(1, 0)).size());
    }

    // мой тест n2: проверка сортировки двух тренировок в один час, но разные минуты
    @Test
    void testSortTwoTrainingsInOneHourAndAnotherMinutes() {
        Timetable timetable = new Timetable();
        Group group1 = new Group("Скачки на лягушках", Age.ADULT, 60);
        Group group2 = new Group("я не знаю как это называть", Age.ADULT, 60);
        Group group3 = new Group("грустная тренировка", Age.ADULT, 60);
        Coach coach = new Coach("Березовый", "Лист", "АААААА");
        TrainingSession trainingSession1 = new TrainingSession(group1, coach, DayOfWeek.MONDAY, new TimeOfDay(1, 10));
        TrainingSession trainingSession2 = new TrainingSession(group2, coach, DayOfWeek.MONDAY, new TimeOfDay(1, 50));
        TrainingSession trainingSession3 = new TrainingSession(group3, coach, DayOfWeek.MONDAY, new TimeOfDay(1, 51));
        timetable.addNewTrainingSession(trainingSession1);
        timetable.addNewTrainingSession(trainingSession2);
        timetable.addNewTrainingSession(trainingSession3);
        Assertions.assertEquals(trainingSession1, timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).getFirst());
        Assertions.assertEquals(trainingSession2, timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).get(1));
        Assertions.assertEquals(trainingSession3, timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).getLast());
    }

    // мой тест n3: проверка пустого расписания
    @Test
    void testEmptyTimetable() {
        Timetable timetable = new Timetable();
        List<TrainingSession> day = timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        List<TrainingSession> dayTime = timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(0, 0));

        Assertions.assertNotNull(day);
        Assertions.assertNotNull(dayTime);

        Assertions.assertTrue(day.isEmpty());
        Assertions.assertTrue(dayTime.isEmpty());
    }

    //тесты для тренеров

    // тест сортировки тренеров
    @Test
    void testCoachSort() {
        Timetable timetable = new Timetable();
        Group group1 = new Group("Тренировкоо плавоньее", Age.ADULT, 60);
        Coach coach1 = new Coach("Adult", "Swim", "Trainer");
        TrainingSession trainingSession1 = new TrainingSession(group1, coach1, DayOfWeek.MONDAY, new TimeOfDay(1, 0));
        TrainingSession trainingSession2 = new TrainingSession(group1, coach1, DayOfWeek.MONDAY, new TimeOfDay(1, 0));
        timetable.addNewTrainingSession(trainingSession1);
        timetable.addNewTrainingSession(trainingSession2);

        Group group2 = new Group("Скачки на лягушках", Age.ADULT, 60);
        Coach coach2 = new Coach("Березовый", "Лист", "АААААА");
        TrainingSession trainingSession3 = new TrainingSession(group2, coach2, DayOfWeek.MONDAY, new TimeOfDay(1, 10));
        TrainingSession trainingSession4 = new TrainingSession(group2, coach2, DayOfWeek.MONDAY, new TimeOfDay(1, 50));
        TrainingSession trainingSession5 = new TrainingSession(group2, coach2, DayOfWeek.MONDAY, new TimeOfDay(1, 51));
        timetable.addNewTrainingSession(trainingSession3);
        timetable.addNewTrainingSession(trainingSession4);
        timetable.addNewTrainingSession(trainingSession5);

        Assertions.assertEquals(timetable.getCountByCoaches().getFirst().getCoach(), coach2);
        Assertions.assertEquals(timetable.getCountByCoaches().getLast().getCoach(), coach1);
    }

    // тест при создании двух объектов тренеров с одним ФИО, в тз сказано "Можно считать, что связка Ф. И. О. уникально идентифицирует тренера.",
    // значит, при создании новго тренера с тем же ФИО подсчет тренировок должен выдать одного и сумму его тренировок

    @Test
    void testZeroTrainingCoach() {
        Timetable timetable = new Timetable();

        Coach coach1 = new Coach("Я", "ТАКОЙ", "ОДИН!");
        Coach coach2 = new Coach("Я", "ТАКОЙ", "ОДИН!");
        Group group = new Group("почему они так похожи", Age.ADULT, 1);
        TrainingSession trainingSession1 = new TrainingSession(group, coach1, DayOfWeek.MONDAY, new TimeOfDay(10, 10));
        TrainingSession trainingSession2 = new TrainingSession(group, coach1, DayOfWeek.MONDAY, new TimeOfDay(11, 10));
        TrainingSession trainingSession3 = new TrainingSession(group, coach1, DayOfWeek.MONDAY, new TimeOfDay(12, 10));
        TrainingSession trainingSession4 = new TrainingSession(group, coach2, DayOfWeek.MONDAY, new TimeOfDay(13, 10));

        timetable.addNewTrainingSession(trainingSession1);
        timetable.addNewTrainingSession(trainingSession2);
        timetable.addNewTrainingSession(trainingSession3);
        timetable.addNewTrainingSession(trainingSession4);

        List<CounterOfTrainings> list = timetable.getCountByCoaches();
        Coach coach = list.getFirst().getCoach();

        Assertions.assertEquals(1, list.size());
        Assertions.assertEquals(coach1, coach);
        Assertions.assertEquals(coach2, coach);
        Assertions.assertEquals(4, list.getFirst().getCount());
    }

    // Тест пустого расписания

    @Test
    void testCoachListInEmptyTimetable() {
        Timetable timetable = new Timetable();

        List<CounterOfTrainings> list = timetable.getCountByCoaches();
        Assertions.assertNotNull(list);
        Assertions.assertTrue(list.isEmpty());
    }
}

