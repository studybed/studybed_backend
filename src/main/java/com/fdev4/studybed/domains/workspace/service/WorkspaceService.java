package com.fdev4.studybed.domains.workspace.service;

import org.springframework.stereotype.Service;

import com.fdev4.studybed.domains.workspace.Workspace;
import com.fdev4.studybed.domains.workspace.dto.MakeupDtoIn;
import com.fdev4.studybed.domains.workspace.repository.WorkspaceRepository;
import com.fdev4.studybed.domains.workspace_member.dto.SaveWorkspaceMemberDtoIn;
import com.fdev4.studybed.domains.workspace_member.service.WorkspaceMemberService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class WorkspaceService {
    private final WorkspaceRepository workspaceRepository;
    private final WorkspaceMemberService workspaceMemberService;

    public String makeup(MakeupDtoIn input) {
        if (workspaceRepository.findBySlug(input.slug()) != null) {
            return "WORKSPACE_ALREADY_EXIST";
        }
        Workspace workspace = Workspace.from(input);
        workspaceRepository.save(workspace);

        workspaceMemberService.saveWorkspaceMember(
                SaveWorkspaceMemberDtoIn.builder().userId(input.ownerId())
                        .workspaceId(workspace.getWorkspaceId()).build());
        return "SUCCESS";
    }
}
