package com.portofolio.service;

import com.portofolio.model.Education;
import com.portofolio.model.Profile;
import com.portofolio.model.Skill;
import org.springframework.stereotype.Service;

import java.util.List;

/** Data statis portofolio (profil, pendidikan, keahlian). */
@Service
public class PortfolioService {

    private final Profile profile = new Profile(
            "Yohana Yemima Risnauli",
            "202515060",
            "Teknologi Rekayasa Perangkat Lunak",
            "/img/foto.jpg",
            "Mahasiswa Teknologi Rekayasa Perangkat Lunak yang cerdas, berpikir logis, dan tertarik pada teknologi. "
                    + "Berminat pada pengembangan sistem berbasis web, desain UI/UX, desain grafis, dan fotografi.",
            "yohanayemima@mhs.cwe.ac.id",
            "https://github.com/yohanamima7-oss");

    private final List<Education> educations = List.of(
            new Education("Politeknik Kelapa Sawit Citra Widya Edukasi", "Teknologi Rekayasa Perangkat Lunak", "2025 - sekarang"),
            new Education("SMKN 1 Sampit", "Pemasaran", "Lulus 2023"));

    private final List<Skill> skills = List.of(
            new Skill("Desain Grafis", 60),
            new Skill("Fotografi", 60),
            new Skill("Cooking", 60),
            new Skill("Membuat Database", 35),
            new Skill("Membuat Editor", 35));

    public Profile getProfile() { return profile; }
    public List<Education> getEducations() { return educations; }
    public List<Skill> getSkills() { return skills; }
}
