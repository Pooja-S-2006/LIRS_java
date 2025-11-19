package com.example.localissues.web;

import com.example.localissues.service.IssueService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final IssueService issueService;

    public HomeController(IssueService issueService) {
        this.issueService = issueService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("issues", issueService.findAll());
        return "index";
    }
}
