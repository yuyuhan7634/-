package org.example.cloud.demo.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data//自动生成getter\setter函数toString、equals、hashCode
@AllArgsConstructor//自动生成一个包含所有字段的构造方法
@NoArgsConstructor//自动生成无参构造方法：
public class Result<T> {
    private Integer code;
    private String message;
    private T data;

    public static <T> Result<T> success(T data) {
        return new Result<>(200, "操作成功", data);
    }

    public static <T> Result<T> success(String message, T data) {
        return new Result<>(200, message, data);
    }//自定义成功信息

    public static <T> Result<T> error(String message) {
        return new Result<>(500, message, null);
    }
}//统一后端给前端的返回格式：code、message、data
