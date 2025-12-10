package ru.yandex.practicum.sleeptracker;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class SleepTrackerApp {

    private static final List<Function<List<SleepingSession>, SleepAnalysisResult>>
            analysisFunctions = Arrays.asList(
                    new TotalSessionsFunction(),
                    new MinDurationFunction(),
                    new MaxDurationFunction(),
                    new AverageDurationFunction(),
                    new BadSleepCountFunction(),
                    new SleeplessNightsFunction(),
                    new ChronotypeFunction()
            );

    public static void main(String[] args) {
        Path path = Paths.get("src/main/resources/sleep_log.txt");

        try (BufferedReader reader = Files.newBufferedReader(path)) {
            List<SleepingSession> sessions = reader.lines()
                    .map(SleepingSession::parse)
                    .collect(Collectors.toList());

            analysisFunctions.stream()
                    .map(function -> function.apply(sessions))
                    .forEach(System.out::println);
        } catch (NoSuchFileException e) {
            System.out.println("Файл не найден!");
        } catch (IOException e) {
            System.out.println("Ошибка при чтении!" + e.getMessage());
        } catch (Exception e) {
            System.out.println("Неизвестная ошибка: " + e.getMessage());
            e.printStackTrace();
        }
    }
}