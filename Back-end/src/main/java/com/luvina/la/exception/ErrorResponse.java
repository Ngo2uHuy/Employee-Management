/*
 * Copyright(C) 2023 Luvina Software Company
 *
 * .java, July 3, 2023 ng2uhuy
 */
package com.luvina.la.exception;

import lombok.Data;
/**
 * Thể hiện của error response
 *
 * @author ng2uhuy
 */
@Data
public class ErrorResponse {
    private String code;
    private ErrorMessage message;

    public ErrorResponse(String code, ErrorMessage message) {
        this.code = code;
        this.message = message;
    }

}
