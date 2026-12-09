package ru.pokul.MySecondTestAppSpringBoot.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import ru.pokul.MySecondTestAppSpringBoot.model.Positions;

import java.time.Year;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.within;

class AnnualBonusServiceImplTest {

    private final AnnualBonusServiceImpl service = new AnnualBonusServiceImpl();

    @Test
    void calculate() {

        // given
        Positions position = Positions.HR;
        double bonus = 2.0;
        int workDays = 243;
        double salary = 100000.00;
        int year = 2023; // невисокосный год: 365 дней

        // when
        double result = service.calculate(position, salary, bonus, workDays, year);

        // then
        double expected = 360493.8271604938;
        assertThat(result).isCloseTo(expected, within(0.001));
    }

    @Test
    void calculateForCurrentYear() {
        double result = service.calculate(Positions.DEV, 100000.00, 2.3, 250);
        double expected = service.calculate(Positions.DEV, 100000.00, 2.3, 250, Year.now().getValue());
        assertThat(result).isEqualTo(expected);
    }

    @Test
    void calculateInLeapYearUses366Days() {
        double leap = service.calculate(Positions.HR, 100000.00, 2.0, 243, 2024);
        double common = service.calculate(Positions.HR, 100000.00, 2.0, 243, 2023);
        assertThat(leap).isCloseTo(100000.00 * 2.0 * 366 * 1.2 / 243, within(0.001));
        assertThat(leap).isGreaterThan(common);
    }

    @ParameterizedTest
    @CsvSource({"2023,365", "2024,366", "1900,365", "2000,366", "2026,365"})
    void daysInYear(int year, int expectedDays) {
        assertThat(service.daysInYear(year)).isEqualTo(expectedDays);
    }

    @Test
    void calculateQuarterlyForManager() {

        // given
        Positions position = Positions.TL;
        double salary = 100000.00;
        double bonus = 2.0;
        int workDays = 250;
        int year = 2023;

        // when
        double result = service.calculateQuarterly(position, salary, bonus, workDays, year);

        // then
        double expected = 100000.00 * 2.0 * 365 * 2.6 / 250 / 4;
        assertThat(result).isCloseTo(expected, within(0.001));
        assertThat(result * 4).isCloseTo(service.calculate(position, salary, bonus, workDays, year), within(0.001));
    }

    @ParameterizedTest
    @CsvSource({"DEV", "HR", "QA"})
    void calculateQuarterlyForNotManagerThrows(Positions position) {
        assertThatThrownBy(() -> service.calculateQuarterly(position, 100000.00, 2.0, 250, 2023))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(position.name());
    }

    @Test
    void managersFlags() {
        assertThat(Positions.TL.isManager()).isTrue();
        assertThat(Positions.PM.isManager()).isTrue();
        assertThat(Positions.CTO.isManager()).isTrue();
        assertThat(Positions.DEV.isManager()).isFalse();
        assertThat(Positions.HR.isManager()).isFalse();
        assertThat(Positions.QA.isManager()).isFalse();
    }

}
