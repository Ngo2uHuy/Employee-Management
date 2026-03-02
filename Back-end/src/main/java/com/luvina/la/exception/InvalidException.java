package com.luvina.la.exception;

import lombok.Data;

@Data
public class InvalidException extends Exception{
    private String code;
    private ErrorMessage errorMessage;
    public InvalidException(String code,ErrorMessage errorMessage){
        this.code=code;
        this.errorMessage=errorMessage;
    }
}
