package com.portofolio.controller;

import com.portofolio.model.ContactMessage;
import com.portofolio.model.Profile;
import com.portofolio.model.Project;
import com.portofolio.model.Skill;
import com.portofolio.service.ContactService;
import com.portofolio.service.PortfolioService;
import com.portofolio.service.ProjectService;
import com.portofolio.service.SkillService;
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
    private final SkillService skills;
    private final ProjectService projects;
    private final ContactService contacts;

    public ApiController(PortfolioService portfolio, SkillService skills,
                         ProjectService projects, ContactService contacts) {
        this.portfolio = portfolio;
        this.skills = skills;
        this.projects = projects;
        this.contacts = contacts;
    }

    @GetMapping("/profile")
    public Profile profile() { return portfolio.getProfile(); }

    @GetMapping("/skills")
    public List<Skill> allSkills() { return skills.findAll(); }

    @GetMapping("/skills/{id}")
    public ResponseEntity<?> skillById(@PathVariable Long id) {
        return skills.findById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> notFound("Skill", id));
    }

    @PostMapping("/skills")
    public ResponseEntity<Skill> createSkill(@Valid @RequestBody Skill skill) {
        return ResponseEntity.status(HttpStatus.CREATED).body(skills.add(skill));
    }

    @PutMapping("/skills/{id}")
    public ResponseEntity<?> updateSkill(@PathVariable Long id, @Valid @RequestBody Skill skill) {
        return skills.update(id, skill)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> notFound("Skill", id));
    }

    @DeleteMapping("/skills/{id}")
    public ResponseEntity<?> deleteSkill(@PathVariable Long id) {
        return skills.delete(id) ? ResponseEntity.noContent().build() : notFound("Skill", id);
    }

    @GetMapping("/projects")
    public List<Project> allProjects() { return projects.findAll(); }

    @GetMapping("/projects/{id}")
    public ResponseEntity<?> projectById(@PathVariable Long id) {
        return projects.findById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> notFound("Proyek", id));
    }

    @PostMapping("/projects")
    public ResponseEntity<Project> create(@Valid @RequestBody Project project) {
        return ResponseEntity.status(HttpStatus.CREATED).body(projects.add(project));
    }

    @PutMapping("/projects/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @Valid @RequestBody Project project) {
        return projects.update(id, project)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> notFound("Proyek", id));
    }

    @DeleteMapping("/projects/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        return projects.delete(id) ? ResponseEntity.noContent().build() : notFound("Proyek", id);
    }

    @GetMapping("/contact")
    public List<ContactMessage> allContacts() { return contacts.findAll(); }

    @GetMapping("/contact/{id}")
    public ResponseEntity<?> contactById(@PathVariable Long id) {
        return contacts.findById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> notFound("Kontak", id));
    }

    @PostMapping("/contact")
    public ResponseEntity<ContactMessage> contact(@Valid @RequestBody ContactMessage message) {
        return ResponseEntity.status(HttpStatus.CREATED).body(contacts.save(message));
    }

    @PutMapping("/contact/{id}")
    public ResponseEntity<?> updateContact(@PathVariable Long id, @Valid @RequestBody ContactMessage message) {
        return contacts.update(id, message)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> notFound("Kontak", id));
    }

    @DeleteMapping("/contact/{id}")
    public ResponseEntity<?> deleteContact(@PathVariable Long id) {
        return contacts.delete(id) ? ResponseEntity.noContent().build() : notFound("Kontak", id);
    }

    private ResponseEntity<?> notFound(String item, Long id) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("status", 404, "pesan", item + " dengan id " + id + " tidak ditemukan"));
    }
}