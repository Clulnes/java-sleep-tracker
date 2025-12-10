package ru.yandex.practicum.sleeptracker;

import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ChronotypeFunction implements Function<List<SleepingSession>, SleepAnalysisResult> {

    @Override
    public SleepAnalysisResult apply(List<SleepingSession> sessions) {
        if (sessions.isEmpty()) {
            return new SleepAnalysisResult("Хронотип пользователя: ", "Неизвестно");
        }

        Map<Chronotype, Long> stats = sessions.stream()
                .filter(session -> session.getDurationInMinutes() > 100)
                .map(this::determineChronotype)
                .collect(Collectors.groupingBy(type -> type, Collectors.counting()));

        long skylarks = stats.getOrDefault(Chronotype.SKYLARK, 0L);
        long owls = stats.getOrDefault(Chronotype.OWL, 0L);
        long pigeons = stats.getOrDefault(Chronotype.PIGEON, 0L);

        Chronotype result;

        if (skylarks > owls && skylarks > pigeons) {
            result = Chronotype.SKYLARK;
        } else if (owls > skylarks && owls > pigeons) {
            result = Chronotype.OWL;
        } else {
            result = Chronotype.PIGEON;
        }

        return new SleepAnalysisResult("Хронотип пользователя: ", result);
    }

    private Chronotype determineChronotype(SleepingSession session) {
        LocalTime start = session.getStartTime().toLocalTime();
        LocalTime end = session.getEndTime().toLocalTime();

        if (start.isAfter(LocalTime.of(23, 0)) && end.isAfter(LocalTime.of(9, 0))) {
            return Chronotype.OWL;
        }

        if (start.isBefore(LocalTime.of(22, 0)) && end.isBefore(LocalTime.of(7, 0))) {
            return Chronotype.SKYLARK;
        }

        return Chronotype.PIGEON;
    }
}
