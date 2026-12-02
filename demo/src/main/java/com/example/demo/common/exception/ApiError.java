package com.example.demo.common.exception;


public record ApiError(String code, String message) {

    public static ApiError of(ErrorCode errorCode){
        return new ApiError(errorCode.name(), errorCode.getMessage());
    }

    public static ApiError of(ErrorCode errorCode, String message){
        return new ApiError(errorCode.name(),message);
    }
}