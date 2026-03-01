package com.util;

import lombok.Data;
import java.io.Serializable;
import java.util.Date;

/**
 * 通用返回结果工具类
 * 支持所有数据类型：基本类型、实体类、List/Map、分页对象、null 等
 * 适配 Result<?> 泛型写法，前后端交互标准化
 */
@Data
public class Result<T> implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 状态码枚举（规范所有返回码，避免魔法值）
     */
    public enum Code {
        SUCCESS(200, "操作成功"),
        PARAM_ERROR(400, "参数错误"),
        UNAUTHORIZED(401, "未登录/Token过期"),
        FORBIDDEN(403, "权限不足"),
        NOT_FOUND(404, "资源不存在"),
        SERVER_ERROR(500, "服务器内部错误");

        private final int code;
        private final String defaultMsg;

        Code(int code, String defaultMsg) {
            this.code = code;
            this.defaultMsg = defaultMsg;
        }

        public int getCode() {
            return code;
        }

        public String getDefaultMsg() {
            return defaultMsg;
        }
    }

    // ========== 核心字段（前后端完全对齐） ==========
    /** 状态码（200成功/400参数错/401未登录等） */
    private int code;
    /** 提示信息 */
    private String message;
    /** 数据体（泛型T支持任意类型：String/Integer/实体类/List/Map/null） */
    private T data;
    /** 请求时间戳（毫秒） */
    private long timestamp;

    // 私有构造，仅通过静态方法创建
    private Result(Code code, String message, T data) {
        this.code = code.getCode();
        this.message = message;
        this.data = data;
        this.timestamp = new Date().getTime();
    }

    // ========== 通用返回方法（覆盖所有数据类型） ==========
    /**
     * 成功返回（带任意类型数据）
     * 示例：Result.success(user) / Result.success(list) / Result.success(100)
     */
    public static <T> Result<T> success(T data) {
        return new Result<>(Code.SUCCESS, Code.SUCCESS.getDefaultMsg(), data);
    }

    /**
     * 成功返回（带数据+自定义提示）
     * 示例：Result.success("登录成功", user)
     */
    public static <T> Result<T> success(String message, T data) {
        return new Result<>(Code.SUCCESS, message, data);
    }

    /**
     * 成功返回（无数据）
     * 示例：Result.success()
     */
    public static <T> Result<T> success() {
        return new Result<>(Code.SUCCESS, Code.SUCCESS.getDefaultMsg(), null);
    }

    /**
     * 失败返回（自定义提示）
     * 示例：Result.fail("用户名或密码错误")
     */
    public static <T> Result<T> fail(String message) {
        return new Result<>(Code.SERVER_ERROR, message, null);
    }

    /**
     * 失败返回（自定义状态码+提示）
     * 示例：Result.fail(Code.PARAM_ERROR, "账号不能为空")
     */
    public static <T> Result<T> fail(Code code, String message) {
        return new Result<>(code, message, null);
    }

    /**
     * 参数错误返回（快捷方法）
     * 示例：Result.paramError("密码长度不能小于6位")
     */
    public static <T> Result<T> paramError(String message) {
        return new Result<>(Code.PARAM_ERROR, message, null);
    }

    /**
     * 未登录返回（快捷方法）
     * 示例：Result.unAuthorized("Token已过期，请重新登录")
     */
    public static <T> Result<T> unAuthorized(String message) {
        return new Result<>(Code.UNAUTHORIZED, message, null);
    }

    /**
     * 权限不足返回（快捷方法）
     * 示例：Result.forbidden("仅管理员可删除课程")
     */
    public static <T> Result<T> forbidden(String message) {
        return new Result<>(Code.FORBIDDEN, message, null);
    }

    /**
     * 资源不存在返回（快捷方法）
     * 示例：Result.notFound("该书画作品不存在")
     */
    public static <T> Result<T> notFound(String message) {
        return new Result<>(Code.NOT_FOUND, message, null);
    }

    // ========== 兼容 Result<?> 写法的快捷方法 ==========
    /**
     * 通用成功返回（适配 Result<?>）
     * 示例：Result.ok(userList)
     */
    public static Result<?> ok(Object data) {
        return new Result<>(Code.SUCCESS, Code.SUCCESS.getDefaultMsg(), data);
    }

    /**
     * 通用失败返回（适配 Result<?>）
     * 示例：Result.error("操作失败")
     */
    public static Result<?> error(String message) {
        return new Result<>(Code.SERVER_ERROR, message, null);
    }
}