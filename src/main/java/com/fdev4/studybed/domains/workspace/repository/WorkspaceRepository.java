package com.fdev4.studybed.domains.workspace.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.fdev4.studybed.domains.workspace.Workspace;

@Repository
public interface WorkspaceRepository extends JpaRepository<Workspace, UUID> {
    Workspace findBySlug(String slug);
}
