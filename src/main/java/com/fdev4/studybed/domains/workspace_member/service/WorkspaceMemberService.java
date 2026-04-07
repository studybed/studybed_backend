package com.fdev4.studybed.domains.workspace_member.service;

import java.time.LocalDate;
import java.util.Optional;

import javax.management.RuntimeErrorException;

import org.springframework.data.crossstore.ChangeSetPersister.NotFoundException;
import org.springframework.stereotype.Service;

import com.fdev4.studybed.domains.user.repository.UserRepository;
import com.fdev4.studybed.domains.user.User;
import com.fdev4.studybed.domains.workspace.Workspace;
import com.fdev4.studybed.domains.workspace.repository.WorkspaceRepository;
import com.fdev4.studybed.domains.workspace_member.WorkspaceMember;
import com.fdev4.studybed.domains.workspace_member.dto.SaveWorkspaceMemberDtoIn;
import com.fdev4.studybed.domains.workspace_member.repository.WorkspaceMemberRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class WorkspaceMemberService {
    private final WorkspaceMemberRepository workspaceMemberRepository;
    private final UserRepository userRepository;
    private final WorkspaceRepository workspaceRepository;

    public WorkspaceMember saveWorkspaceMember(SaveWorkspaceMemberDtoIn input) {
        Optional<User> user = userRepository.findById(input.userId());
        if (user == null) {
            throw new RuntimeException("사용자를 찾을 수 없습니다.");
        }
        Optional<Workspace> workspace = workspaceRepository.findById(input.workspaceId());
        if (workspace == null) {
            throw new RuntimeException("워크스페이스를 찾을 수 없습니다.");
        }
        WorkspaceMember workspaceMember = WorkspaceMember.builder()
                // .user(user)
                // .workspace(workspace)
                // .role(user.getRole)
                .joinedAt(LocalDate.now())
                .createdAt(LocalDate
                        .now())
                .build();
        return workspaceMemberRepository.save(workspaceMember);
    }
}
