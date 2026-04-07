package com.fdev4.studybed.domains.workspace.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import org.springframework.web.bind.annotation.PostMapping;

import com.fdev4.studybed.domains.workspace.Workspace;
import com.fdev4.studybed.domains.workspace.dto.MakeupDtoIn;
import com.fdev4.studybed.domains.workspace.service.WorkspaceService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.net.URI;
import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequiredArgsConstructor
public class WorkspaceController {
    private final WorkspaceService workspaceService;

    // POST Method: 워크스페이스 생성
    @PostMapping("/makeup")
    public String postMethodName(@RequestBody MakeupDtoIn request) {
        return workspaceService.makeup(request);
}
}