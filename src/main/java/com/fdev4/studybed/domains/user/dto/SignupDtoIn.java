package com.fdev4.studybed.domains.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "회원가입 요청 DTO")
public record SignupDtoIn(
        @Schema(description = "이름") String name,

        @Schema(description = "이메일") String email,

        @Schema(description = "비밀번호") String password,

        @Schema(description = "2FA 사용 여부") Boolean isTwoFa,

        @Schema(description = "생체인증 사용 여부") Boolean isFido) {
}
