package com.fdev4.studybed.domains.workspace_member;

import java.time.LocalDate;
import java.util.UUID;

import com.fdev4.studybed.domains.user.User;
import com.fdev4.studybed.domains.workspace.Workspace;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@Entity
@Table(name = "workspace_members")
public class WorkspaceMember {
    @Id
    @Column(name = "member_id")
    private UUID memberId;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "workspace_id")
    private Workspace workspace;

    private String role; // 추후 enum으로 변경

    @Column(name = "joined_at")
    private LocalDate joinedAt;

    @Column(name = "created_at")
    private LocalDate createdAt;

    @Column(name = "updated_at")
    @Builder.Default
    private LocalDate updatedAt = LocalDate.now();

    @Column(name = "deleted_at")
    private LocalDate deletedAt;

}
