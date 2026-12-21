package com.portofolio.service;

import com.portofolio.model.Project;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProjectService {

    private final List<Project> projects = new CopyOnWriteArrayList<>();
    private final AtomicLong counter = new AtomicLong();

    public ProjectService() {
        add(new Project(null, "Sistem Manajemen Mahasiswa (CRUD)",
                "Sistem manajemen data mahasiswa dengan fitur tambah, lihat, ubah, dan hapus data (CRUD).",
                "CRUD, Visual Studio Code"));
        add(new Project(null, "Sistem Peminjaman Kebun Setu Subang",
                "Sistem berbasis web agar peminjaman kebun dapat dilakukan melalui web dan datanya tersimpan langsung di database.",
                "Web, MySQL, Draw.io"));
        add(new Project(null, "Desain UI/UX Aplikasi Sawit",
                "Perancangan desain UI/UX untuk tampilan aplikasi bertema sawit.",
                "Figma, UI/UX"));
    }

    public List<Project> findAll() { return List.copyOf(projects); }

    public Optional<Project> findById(Long id) {
        return projects.stream().filter(p -> p.id().equals(id)).findFirst();
    }

    public Project add(Project p) {
        Project baru = new Project(counter.incrementAndGet(), p.judul(), p.deskripsi(), p.teknologi());
        projects.add(baru);
        return baru;
    }

    public Optional<Project> update(Long id, Project p) {
        for (int i = 0; i < projects.size(); i++) {
            if (projects.get(i).id().equals(id)) {
                Project baru = new Project(id, p.judul(), p.deskripsi(), p.teknologi());
                projects.set(i, baru);
                return Optional.of(baru);
            }
        }
        return Optional.empty();
    }

    public boolean delete(Long id) {
        return projects.removeIf(p -> p.id().equals(id));
    }
}
