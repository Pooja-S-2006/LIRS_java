package com.example.localissues.web;

import com.example.localissues.domain.IssueReport;
import com.example.localissues.service.IssueService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/issues")
public class IssueController {

    private final IssueService issueService;

    public IssueController(IssueService issueService) {
        this.issueService = issueService;
    }

    @GetMapping
    public List<IssueReport> list() { return issueService.findAll(); }

    @PostMapping
    public ResponseEntity<IssueReport> create(@Valid @RequestBody IssueReport issue) {
        IssueReport saved = issueService.create(issue);
        return ResponseEntity.created(URI.create("/api/issues/" + saved.getId())).body(saved);
    }
}
