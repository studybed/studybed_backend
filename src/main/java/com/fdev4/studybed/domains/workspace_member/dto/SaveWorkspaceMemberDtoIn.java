package com.fdev4.studybed.domains.workspace_member.dto;

import java.util.UUID;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

@Builder
@Schema(description = "워크스페이스멤버저장 요청 DTO")
public record SaveWorkspaceMemberDtoIn(
        @Schema(description = "워크스페이스 id") UUID workspaceId,

        @Schema(description = "사용자 id") UUID userId) {
}
