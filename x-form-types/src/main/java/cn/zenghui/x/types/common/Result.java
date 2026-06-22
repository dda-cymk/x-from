package cn.zenghui.x.types.common;

import java.io.Serializable;

/**
 * 通用返回结果
 */
public class Result<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    private String code;
    private String info;
    private T data;

    public Result() {
    }

    public Result(String code, String info) {
        this.code = code;
        this.info = info;
    }

    public Result(String code, String info, T data) {
        this.code = code;
        this.info = info;
        this.data = data;
    }

    public static <T> Result<T> success() {
        return new Result<>("0000", "成功");
    }

    public static <T> Result<T> success(T data) {
        return new Result<>("0000", "成功", data);
    }

    public static <T> Result<T> success(String info, T data) {
        return new Result<>("0000", info, data);
    }

    public static <T> Result<T> failure(String code, String info) {
        return new Result<>(code, info);
    }

    public static <T> Result<T> failure(String info) {
        return new Result<>("9999", info);
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getInfo() {
        return info;
    }

    public void setInfo(String info) {
        this.info = info;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return "Result{" +
                "code='" + code + '\'' +
                ", info='" + info + '\'' +
                ", data=" + data +
                '}';
    }
}
