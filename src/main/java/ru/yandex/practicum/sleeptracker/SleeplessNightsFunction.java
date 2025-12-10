package ru.yandex.practicum.sleeptracker;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.function.Function;

public class SleeplessNightsFunction implements Function<List<SleepingSession>, SleepAnalysisResult> {

    @Override
    public SleepAnalysisResult apply(List<SleepingSession> sessions) {
        if (sessions.isEmpty()) {
            return new SleepAnalysisResult("Количество бессонных ночей: ", 0);
        }

        SleepingSession firstSession = sessions.get(0);
        SleepingSession lastSession = sessions.get(sessions.size() - 1);

        LocalDate firstDate = firstSession.getStartTime().toLocalDate();
        LocalDate endDate = lastSession.getEndTime().toLocalDate();

        if (firstSession.getStartTime().toLocalTime().isAfter(LocalTime.of(12, 0))) {
            firstDate = firstDate.plusDays(1);
        }

        long sleeplessCount = firstDate.datesUntil(endDate.plusDays(1))
                .filter(date -> isSleeplessNight(date, sessions))
                .count();

        return new SleepAnalysisResult("Количество бессоных ночей: ", sleeplessCount);
    }

    private boolean isSleeplessNight(LocalDate date, List<SleepingSession> sessions) {
        LocalDateTime nightStart = date.atStartOfDay();
        LocalDateTime nightEnd = date.atTime(LocalTime.of(6, 0));

        boolean wasSleeping = sessions.stream()
                .anyMatch(session ->
                        session.getStartTime().isBefore(nightEnd) && session.getEndTime().isAfter(nightStart));

        return !wasSleeping;
    }
}
