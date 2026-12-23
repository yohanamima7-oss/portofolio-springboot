package com.portofolio.controller;

import com.portofolio.service.PortfolioService;
import com.portofolio.service.ProjectService;
import com.portofolio.service.SkillService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    private final PortfolioService portfolio;
    private final SkillService skills;
    private final ProjectService projects;

    public PageController(PortfolioService portfolio, SkillService skills, ProjectService projects) {
        this.portfolio = portfolio;
        this.skills = skills;
        this.projects = projects;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("profile", portfolio.getProfile());
        model.addAttribute("educations", portfolio.getEducations());
        model.addAttribute("skills", skills.findAll());
        model.addAttribute("projects", projects.findAll());
        return "index";
    }
}