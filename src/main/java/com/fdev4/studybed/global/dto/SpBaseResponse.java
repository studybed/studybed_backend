package com.fdev4.studybed.global.dto;

import com.fdev4.studybed.global.exception.SbException;
import com.fdev4.studybed.global.util.DateUtils;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;
import lombok.experimental.SuperBuilder;

@Getter
@SuperBuilder
public class SpBaseResponse {

    @Builder.Default
    @Schema(description = "결과코드")
    private String resultCode = SbException.SUCCESS_CODE;

    @Builder.Default
    @Schema(description = "결과메시지")
    private String resultMsg = SbException.SUCCESS_MSG;

    @Builder.Default
    @Schema(description = "응답시간")
    private String responseTime = DateUtils.formatDate();

}
