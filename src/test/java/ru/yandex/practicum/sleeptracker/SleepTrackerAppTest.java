package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SleepTrackerAppTest {

    @Test
    void testTotalSessionsCount() {
        List<SleepingSession> sessions = Arrays.asList(
                SleepingSession.parse("01.10.25 21:00;02.10.25 08:00;BAD"),
                SleepingSession.parse("03.10.25 22:00;04.10.25 08:00;GOOD")
        );

        TotalSessionsFunction function = new TotalSessionsFunction();
        SleepAnalysisResult result = function.apply(sessions);

        Assertions.assertEquals(2, result.getValue());
    }

    @Test
    void testTotalSessionsEmpty() {
        List<SleepingSession> sessions = Collections.emptyList();
        TotalSessionsFunction function = new TotalSessionsFunction();

        Assertions.assertEquals(0, function.apply(sessions).getValue());
    }

    @Test
    void testMinDuration() {
        List<SleepingSession> sessions = Arrays.asList(
                SleepingSession.parse("08.10.25 23:50;09.10.25 07:10;GOOD"),
                SleepingSession.parse("10.10.25 13:00;10.10.25 14:30;NORMAL")
        );

        MinDurationFunction function = new MinDurationFunction();

        Assertions.assertEquals(90.0, (double) function.apply(sessions).getValue());
    }

    @Test
    void testMinDurationEmpty() {
        List<SleepingSession> sessions = Collections.emptyList();
        MinDurationFunction function = new MinDurationFunction();

        Assertions.assertEquals(0.0, (double) function.apply(sessions).getValue());
    }

    @Test
    void testMaxDuration() {
        List<SleepingSession> sessions = Arrays.asList(
                SleepingSession.parse("08.10.25 23:50;09.10.25 07:10;GOOD"),
                SleepingSession.parse("10.10.25 13:00;10.10.25 14:30;NORMAL")
        );

        MaxDurationFunction function = new MaxDurationFunction();

        Assertions.assertEquals(440.0, (double) function.apply(sessions).getValue());
    }

    @Test
    void testMaxDurationEmpty() {
        List<SleepingSession> sessions = Collections.emptyList();
        MaxDurationFunction function = new MaxDurationFunction();

        Assertions.assertEquals(0.0, (double) function.apply(sessions).getValue());
    }

    @Test
    void testAverageDuration() {
        List<SleepingSession> sessions = Arrays.asList(
                SleepingSession.parse("01.10.25 22:00;01.10.25 23:00;GOOD"),
                SleepingSession.parse("02.10.25 22:00;03.10.25 00:00;GOOD")
        );

        AverageDurationFunction function = new AverageDurationFunction();

        Assertions.assertEquals(90, (double) function.apply(sessions).getValue());
    }

    @Test
    void testAverageDurationEmpty() {
        List<SleepingSession> sessions = Collections.emptyList();
        AverageDurationFunction function = new AverageDurationFunction();

        Assertions.assertEquals(0.0, (double) function.apply(sessions).getValue());
    }

    @Test
    void testBadSleepCount() {
        List<SleepingSession> sessions = Arrays.asList(
                SleepingSession.parse("08.10.25 23:50;09.10.25 07:10;GOOD"),
                SleepingSession.parse("10.10.25 13:00;10.10.25 14:30;NORMAL"),
                SleepingSession.parse("11.10.25 23:50;12.10.25 07:10;BAD"),
                SleepingSession.parse("12.10.25 13:00;13.10.25 14:30;BAD")
        );

        BadSleepCountFunction function = new BadSleepCountFunction();

        Assertions.assertEquals(2L, function.apply(sessions).getValue());
    }

    @Test
    void testBadSleepCountNone() {
        List<SleepingSession> sessions = Arrays.asList(
                SleepingSession.parse("08.10.25 23:50;09.10.25 07:10;GOOD"),
                SleepingSession.parse("10.10.25 13:00;10.10.25 14:30;NORMAL"),
                SleepingSession.parse("11.10.25 23:50;12.10.25 07:10;NORMAL"),
                SleepingSession.parse("12.10.25 13:00;13.10.25 14:30;GOOD")
        );

        BadSleepCountFunction function = new BadSleepCountFunction();

        Assertions.assertEquals(0L, function.apply(sessions).getValue());
    }

    @Test
    void testNoSleeplessNights() {
        List<SleepingSession> sessions = Arrays.asList(
                SleepingSession.parse("08.10.25 23:50;09.10.25 07:10;GOOD"),
                SleepingSession.parse("09.10.25 23:50;10.10.25 07:10;NORMAL")
        );

        SleeplessNightsFunction function = new SleeplessNightsFunction();

        Assertions.assertEquals(0L, function.apply(sessions).getValue());
    }

    @Test
    void testOneSleeplessNightGap() {
        List<SleepingSession> sessions = Arrays.asList(
                SleepingSession.parse("08.10.25 23:50;09.10.25 07:10;GOOD"),
                SleepingSession.parse("10.10.25 23:50;11.10.25 07:10;NORMAL")
        );

        SleeplessNightsFunction function = new SleeplessNightsFunction();

        Assertions.assertEquals(1L, function.apply(sessions).getValue());
    }

    @Test
    void testLateStartIgnoreFirstNight() {
        List<SleepingSession> sessions = Arrays.asList(
                SleepingSession.parse("01.10.25 23:00;02.10.25 07:00;GOOD")
        );

        SleeplessNightsFunction function = new SleeplessNightsFunction();

        Assertions.assertEquals(0L, function.apply(sessions).getValue());
    }

    @Test
    void testDaySleepSessionsIsSleepless() {
        List<SleepingSession> sessions = Arrays.asList(
                SleepingSession.parse("01.10.25 13:00;01.10.25 15:00;GOOD"),
                SleepingSession.parse("02.10.25 14:00;02.10.25 16:00;GOOD")
        );

        SleeplessNightsFunction function = new SleeplessNightsFunction();

        Assertions.assertEquals(1L, function.apply(sessions).getValue());
    }

    @Test
    void testChronotypeSkylark() {
        List<SleepingSession> sessions = Arrays.asList(
                SleepingSession.parse("01.10.25 21:00;02.10.25 06:00;GOOD")
        );

        ChronotypeFunction function = new ChronotypeFunction();

        Assertions.assertEquals(Chronotype.SKYLARK, function.apply(sessions).getValue());
    }

    @Test
    void testChronotypeOwl() {
        List<SleepingSession> sessions = Arrays.asList(
                SleepingSession.parse("01.10.25 23:30;02.10.25 10:00;GOOD")
        );

        ChronotypeFunction function = new ChronotypeFunction();

        Assertions.assertEquals(Chronotype.OWL, function.apply(sessions).getValue());
    }

    @Test
    void testChronotypePigeon() {
        List<SleepingSession> sessions = Arrays.asList(
                SleepingSession.parse("01.10.25 22:30;02.10.25 08:00;GOOD")
        );

        ChronotypeFunction function = new ChronotypeFunction();

        Assertions.assertEquals(Chronotype.PIGEON, function.apply(sessions).getValue());
    }

    @Test
    void testChronotypePigeonIfSameAmountOfSessionsSkylarkAndOwl() {
        List<SleepingSession> sessions = Arrays.asList(
                SleepingSession.parse("01.10.25 21:00;02.10.25 06:00;GOOD"),
                SleepingSession.parse("02.10.25 23:30;03.10.25 10:00;GOOD")
        );

        ChronotypeFunction function = new ChronotypeFunction();

        Assertions.assertEquals(Chronotype.PIGEON, function.apply(sessions).getValue());
    }
}