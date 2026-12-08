package com.library.libraryspringboot.common;

import com.fasterxml.jackson.annotation.JsonInclude;

public final class Result<T> {
    private final int code;
    private final String message;

    private final T data;

    public Result(int code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public Result(int code, String message) {
        this.code = code;
        this.message = message;
        this.data = null;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public T getData() {
        return data;
    }

    public static <T> Result<T> success(T data) { return new Result<>(200, "ok", data); }
    public static <T> Result<T> success() { return new Result<>(200, "ok"); }
    public static <T> Result<T> error(int code, String message) { return new Result<>(code, message); }

    @Override
    public String toString() {
        return "Result{" +
                "code=" + code +
                ", message='" + message + '\'' +
                ", data=" + data +
                '}';
    }
}
