package com.fdev4.studybed.global.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.commons.lang3.StringUtils;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * 날짜 처리 유틸
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class DateUtils {

    /**
     * 날짜 포맷
     * 
     * @param ldt
     * @param pattern
     * @return
     */
    public static String formatDate(LocalDateTime ldt, String pattern) {
        return ldt.format(DateTimeFormatter.ofPattern(StringUtils.defaultIfBlank(pattern, "yyyyMMddHHmmssSSS")));
    }

    public static String formatDate(LocalDateTime ldt) {
        return formatDate(ldt, null);
    }

    public static String formatDate(String pattern) {
        return formatDate(LocalDateTime.now(), pattern);
    }

    public static String formatDate() {
        return formatDate(LocalDateTime.now(), null);
    }
}
