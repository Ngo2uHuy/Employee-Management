/*
 * Copyright(C) 2023 Luvina Software Company
 *
 * .java, July 3, 2023 ng2uhuy
 */
package com.luvina.la.exception;

import lombok.Data;

import java.util.List;
/**
 * Thể hiện format message sẽ trả về
 * @author ng2uhuy
 */
@Data
public class ErrorMessage {
    private String code;
    private List<String> params;

    public ErrorMessage(String code, List<String> params) {
        this.code = code;
        this.params = params;
    }

}
