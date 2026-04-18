package com.byterun.ailangchain4jdemo.common;

import lombok.Data;

@Data
public class R<T> {
    private Integer code;
    private String msg;
    private T data;

    public static <T> R<T> success(T data) {
        R<T> result = new R<>();
        result.setCode(0);
        result.setMsg("成功");
        result.setData(data);
        return result;
    }

    public static <T> R<T> fail(String msg) {
        R<T> result = new R<>();
        result.setCode(-1);
        result.setMsg(msg);
        return result;
    }
}