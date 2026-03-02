/*
 * Copyright(C) 2023 Luvina Software Company
 *
 * .java, July 3, 2023 ng2uhuy
 */
package com.luvina.la.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
/**
 * Xử lý bắt các ngoại lệ
 *
 * @author ng2uhuy
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Xử lý ngoại lệ InvalidException
     *
     * @param ex đối tượng InvalidException
     * @return đối tượng ErrorResponse
     */
    @ExceptionHandler(InvalidException.class)
    @ResponseStatus(HttpStatus.OK)
    public ErrorResponse handleOrderException(InvalidException ex) {
        ErrorResponse errorResponse = new ErrorResponse(ex.getCode(), ex.getErrorMessage());
        return errorResponse;
    }


}
