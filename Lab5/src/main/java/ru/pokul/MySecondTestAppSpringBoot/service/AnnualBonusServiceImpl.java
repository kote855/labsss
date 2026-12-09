package ru.pokul.MySecondTestAppSpringBoot.service;

import org.springframework.stereotype.Service;
import ru.pokul.MySecondTestAppSpringBoot.model.Positions;

import java.time.Year;

@Service
public class AnnualBonusServiceImpl implements AnnualBonusService {

    private static final int QUARTERS_IN_YEAR = 4;

    @Override
    public int daysInYear(int year) {
        return Year.isLeap(year) ? 366 : 365;
    }

    @Override
    public double calculate(Positions positions, double salary, double bonus, int workDays, int year) {
        return salary * bonus * daysInYear(year) * positions.getPositionCoefficient() / workDays;
    }

    @Override
    public double calculate(Positions positions, double salary, double bonus, int workDays) {
        return calculate(positions, salary, bonus, workDays, Year.now().getValue());
    }

    @Override
    public double calculateQuarterly(Positions positions, double salary, double bonus, int workDays, int year) {
        if (!positions.isManager()) {
            throw new IllegalArgumentException(
                    "Квартальная премия рассчитывается только для управленцев, должность: " + positions);
        }
        return calculate(positions, salary, bonus, workDays, year) / QUARTERS_IN_YEAR;
    }

}
