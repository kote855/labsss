package ru.pokul.MySecondTestAppSpringBoot.service;

import org.springframework.stereotype.Service;
import ru.pokul.MySecondTestAppSpringBoot.model.Positions;

@Service
public interface AnnualBonusService {

    /**
     * Количество дней в году: 366 для високосного года, 365 для остальных.
     */
    int daysInYear(int year);

    /**
     * Годовая премия за указанный год.
     */
    double calculate(Positions positions, double salary, double bonus, int workDays, int year);

    /**
     * Годовая премия за текущий год.
     */
    double calculate(Positions positions, double salary, double bonus, int workDays);

    /**
     * Квартальная премия. Рассчитывается только для управленцев (isManager == true),
     * для остальных должностей выбрасывается IllegalArgumentException.
     */
    double calculateQuarterly(Positions positions, double salary, double bonus, int workDays, int year);

}
