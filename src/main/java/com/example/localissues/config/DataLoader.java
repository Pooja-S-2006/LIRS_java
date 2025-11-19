package com.example.localissues.config;

import com.example.localissues.domain.IssueReport;
import com.example.localissues.repository.IssueReportRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner seedIssues(IssueReportRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                IssueReport sample = IssueReport.builder()
                        .title("Pothole near Main St.")
                        .description("Large pothole causing traffic and vehicle damage.")
                        .category("Road")
                        .address("123 Main St")
                        .status(IssueReport.Status.OPEN)
                        .build();
                repo.save(sample);
            }
        };
    }
}
