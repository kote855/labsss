package ru.pokul.MySecondTestAppSpringBoot.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Response {

    /**
     * Уникальный идентификатор сообщения
     */
    private String uid;

    /**
     * Уникальный идентификатор операции
     */
    private String operationUid;

    /**
     * Время создания сообщения
     */
    private String systemTime;

    /**
     * Код результата обработки: success, failed
     */
    private Codes code;

    /**
     * Годовая премия сотрудника
     */
    private Double annualBonus;

    /**
     * Квартальная премия (рассчитывается только для управленцев)
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Double quarterlyBonus;

    /**
     * Код ошибки
     */
    private ErrorCodes errorCode;

    /**
     * Сообщение об ошибке
     */
    private ErrorMessages errorMessage;

}
