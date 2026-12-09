package ru.pokul.MySecondTestAppSpringBoot.model;

import lombok.Getter;

/**
 * Должности сотрудников.
 * positionCoefficient - коэффициент должности, используемый при расчёте премии,
 * manager - признак управленца (менеджера и иного руководителя).
 */
@Getter
public enum Positions {

    DEV(2.2, false),   // Developer - разработчик
    HR(1.2, false),    // HR-specialist - специалист по персоналу
    TL(2.6, true),     // Team Lead - руководитель группы (менеджер)
    QA(1.8, false),    // Quality Assurance - тестировщик
    PM(3.0, true),     // Project Manager - руководитель проекта (менеджер)
    CTO(4.0, true);    // Chief Technical Officer - технический директор (управленец)

    private final double positionCoefficient;
    private final boolean manager;

    Positions(double positionCoefficient, boolean manager) {
        this.positionCoefficient = positionCoefficient;
        this.manager = manager;
    }

}
