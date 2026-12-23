package com.portofolio.service;

import com.portofolio.model.Skill;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class SkillService {

    private final List<Skill> skills = new CopyOnWriteArrayList<>();
    private final AtomicLong counter = new AtomicLong();

    public SkillService() {
        add(new Skill(null, "Desain Grafis", 60));
        add(new Skill(null, "Fotografi", 60));
        add(new Skill(null, "Cooking", 60));
        add(new Skill(null, "Membuat Database", 35));
        add(new Skill(null, "Membuat Editor", 35));
    }

    public List<Skill> findAll() { return List.copyOf(skills); }

    public Optional<Skill> findById(Long id) {
        return skills.stream().filter(s -> s.id().equals(id)).findFirst();
    }

    public Skill add(Skill s) {
        Skill baru = new Skill(counter.incrementAndGet(), s.nama(), s.level());
        skills.add(baru);
        return baru;
    }

    public Optional<Skill> update(Long id, Skill s) {
        for (int i = 0; i < skills.size(); i++) {
            if (skills.get(i).id().equals(id)) {
                Skill baru = new Skill(id, s.nama(), s.level());
                skills.set(i, baru);
                return Optional.of(baru);
            }
        }
        return Optional.empty();
    }

    public boolean delete(Long id) {
        return skills.removeIf(s -> s.id().equals(id));
    }
}