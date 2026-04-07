package com.fdev4.studybed.domains.workspace.dto;

import java.util.UUID;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "워크스페이스 요청 DTO")
public record MakeupDtoIn (
        @Schema(description = "이름") String name,

        @Schema(description = "URL용 고유식별자") String slug,

        @Schema(description = "설명") String description,

        @Schema(description = "이모지 아이콘") String icon,

        @Schema(description = "커버이미지URL") String coverImageUrl, 

        @Schema(description = "소유자") UUID ownerId,

        @Schema(description = "요금제") String plan,

        @Schema(description = "개인여부") Boolean isPersonal,

        @Schema(description = "기타설정") String settings) {
            
}
