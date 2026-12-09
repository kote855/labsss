package ru.pokul.MySpringBoot2Dbase.model;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * Единый формат ответа об успехе или неуспехе выполнения операции.
 */
@Data
@AllArgsConstructor
public class ApiResponse<T> {

    private boolean success;
    private String message;
    private T data;

    public static <T> ApiResponse<T> ok(String message, T data) {
        return new ApiResponse<>(true, message, data);
    }

    public static <T> ApiResponse<T> fail(String message) {
        return new ApiResponse<>(false, message, null);
    }

}
