package com.portofolio.controller;

import com.portofolio.model.ContactMessage;
import com.portofolio.model.Profile;
import com.portofolio.model.Project;
import com.portofolio.model.Skill;
import com.portofolio.service.ContactService;
import com.portofolio.service.PortfolioService;
import com.portofolio.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ApiController {

    private final PortfolioService portfolio;
    private final ProjectService projects;
    private final ContactService contacts;

    public ApiController(PortfolioService portfolio, ProjectService projects, ContactService contacts) {
        this.portfolio = portfolio;
        this.projects = projects;
        this.contacts = contacts;
    }

    @GetMapping("/profile")
    public Profile profile() { return portfolio.getProfile(); }

    @GetMapping("/skills")
    public List<Skill> skills() { return portfolio.getSkills(); }

    @GetMapping("/projects")
    public List<Project> allProjects() { return projects.findAll(); }

    @GetMapping("/projects/{id}")
    public ResponseEntity<?> projectById(@PathVariable Long id) {
        return projects.findById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> notFound(id));
    }

    @PostMapping("/projects")
    public ResponseEntity<Project> create(@Valid @RequestBody Project project) {
        return ResponseEntity.status(HttpStatus.CREATED).body(projects.add(project));
    }

    @PutMapping("/projects/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @Valid @RequestBody Project project) {
        return projects.update(id, project)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> notFound(id));
    }

    @DeleteMapping("/projects/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        return projects.delete(id) ? ResponseEntity.noContent().build() : notFound(id);
    }

    @PostMapping("/contact")
    public ResponseEntity<ContactMessage> contact(@Valid @RequestBody ContactMessage message) {
        return ResponseEntity.status(HttpStatus.CREATED).body(contacts.save(message));
    }

    private ResponseEntity<?> notFound(Long id) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("status", 404, "pesan", "Proyek dengan id " + id + " tidak ditemukan"));
    }
}
