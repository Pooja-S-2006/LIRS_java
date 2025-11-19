package com.example.localissues.service;

import com.example.localissues.domain.IssueReport;
import com.example.localissues.repository.IssueReportRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IssueService {
    private final IssueReportRepository repo;

    public IssueService(IssueReportRepository repo) {
        this.repo = repo;
    }

    public List<IssueReport> findAll() { return repo.findAll(); }
    public IssueReport create(IssueReport issue) { return repo.save(issue); }
}
