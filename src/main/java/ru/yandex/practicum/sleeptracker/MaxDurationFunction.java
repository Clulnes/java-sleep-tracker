package ru.yandex.practicum.sleeptracker;

import java.util.List;
import java.util.function.Function;

public class MaxDurationFunction implements Function<List<SleepingSession>, SleepAnalysisResult> {

    @Override
    public SleepAnalysisResult apply(List<SleepingSession> sessions) {
        double max = sessions.stream()
                .map(SleepingSession::getDurationInMinutes)
                .max(Long::compareTo)
                .orElse(0L);

        return new SleepAnalysisResult("Максимальная продолжительность сна в минутах: ", max);
    }
}
