package com.fdev4.studybed.domains.user;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import com.fdev4.studybed.domains.user.dto.SignupDtoIn;
import com.fdev4.studybed.domains.workspace_member.WorkspaceMember;

import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue
    @Column(name = "user_id")
    private UUID userId;

    private String name;

    private String email;

    private String password;

    @Column(name = "is_two_fa")
    @Builder.Default
    private Boolean isTwoFa = false;

    @Column(name = "is_fido")
    @Builder.Default
    private Boolean isFido = false;

    @OneToMany(mappedBy = "user")
    private List<WorkspaceMember> workspace_members;

    @Column(name = "created_by")
    private UUID createdBy;

    @Column(name = "created_at")
    private LocalDate createdAt;

    @Column(name = "updated_at")
    @Builder.Default
    private LocalDate updatedAt = LocalDate.now();

    @Column(name = "deleted_at")
    private LocalDate deletedAt;

    public static User from(SignupDtoIn input) {
        return new User.UserBuilder()
                .name(input.name())
                .email(input.email())
                .password(input.password())
                .isTwoFa(input.isTwoFa())
                .isFido(input.isFido())
                .createdBy(UUID.randomUUID())
                .createdAt(LocalDate.now())
                .updatedAt(LocalDate.now())
                .build();
    }

    public User setCreatedBy() {
        this.createdBy = this.userId;
        return this;
    }
}
