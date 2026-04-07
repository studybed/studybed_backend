package com.fdev4.studybed.domains.workspace;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import com.fdev4.studybed.domains.user.User;
import com.fdev4.studybed.domains.workspace.dto.MakeupDtoIn;
import com.fdev4.studybed.domains.workspace_member.WorkspaceMember;

import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@Entity
@Table(name = "workspace")
public class Workspace {
    @Id
    @GeneratedValue
    @Column(name = "workspace_id")
    private UUID workspaceId;

    private String name;

    private String slug;

    private String description;

    private String icon;

    @Column(name = "cover_image_url")
    private String coverImageUrl;

    // 외래키라면
    @ManyToOne
    @JoinColumn(name = "owner_id")
    private User owner;
    // @Column(name = "owner_id")
    // private UUID ownerId;

    private String plan;

    private String settings;

    @OneToMany(mappedBy = "workspace")
    private List<WorkspaceMember> workspace_members;

    @Column(name = "is_personal")
    @Builder.Default
    private Boolean isPersonal = false;

    @Column(name = "created_by")
    private UUID createdBy;

    @Column(name = "created_at")
    private LocalDate createdAt;

    @Column(name = "updated_at")
    @Builder.Default
    private LocalDate updatedAt = LocalDate.now();

    @Column(name = "deleted_at")
    private LocalDate deletedAt;

    public static Workspace from(MakeupDtoIn input) {
        return new Workspace.WorkspaceBuilder()
                .name(input.name())
                .slug(input.slug())
                .description(input.description())
                .icon(input.icon())
                .coverImageUrl(input.coverImageUrl())
                //.ownerId(input.ownerId())
                .plan(input.plan())
                .settings(input.settings())
                .isPersonal(input.isPersonal())
                .createdAt(LocalDate.now())
                .build();
    }
}
