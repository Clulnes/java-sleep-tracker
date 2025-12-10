package ru.yandex.practicum.sleeptracker;

import java.util.List;
import java.util.function.Function;

public class MinDurationFunction implements Function<List<SleepingSession>, SleepAnalysisResult> {

    @Override
    public SleepAnalysisResult apply(List<SleepingSession> sessions) {
        double min = sessions.stream()
                .map(SleepingSession::getDurationInMinutes)
                .min(Long::compareTo)
                .orElse(0L);

        return new SleepAnalysisResult("Минимальная продолжительность сна в минутах: ", min);
    }
}
