package com.fdev4.studybed.global.exception;

import org.apache.commons.lang3.StringUtils;

import lombok.Getter;

/**
 * 비즈니스로직 오류처리 Exception
 */
@Getter
public class SbException extends RuntimeException {

    // 자주 사용하는 오류코드
    public static final String SUCCESS_CODE = "E000000";
    public static final String SUCCESS_MSG = "SUCCESS";

    public static final String ERROR_FAIL_CODE = "E999999";
    public static final String ERROR_FAIL_MSG = "FAIL";

    private final String errorCode;
    private final transient Object[] args;

    public SbException(String errorCode, Object... args) {

        super();

        this.errorCode = StringUtils.defaultIfBlank(errorCode, ERROR_FAIL_CODE);
        this.args = args;
    }

    public SbException(String errorCode, String... args) {
        this(errorCode, (Object[]) args);
    }
}
