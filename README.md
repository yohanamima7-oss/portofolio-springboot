# Portofolio Web Berbasis Spring Boot

Portofolio pribadi berbentuk halaman web (Thymeleaf) yang datanya juga tersedia lewat endpoint REST (JSON).
Seluruh endpoint diuji menggunakan HTTPie.

## Identitas
- Nama : Yohana Yemima Risnauli
- NIM : 202515060
- Program Studi : Teknologi Rekayasa Perangkat Lunak
- Kampus : Politeknik Kelapa Sawit Citra Widya Edukasi

## Teknologi
Java 21, Spring Boot 3.5.6, Maven, Spring Web, Thymeleaf, Validation.
Tampilan memakai HTML, CSS buatan sendiri, dan sedikit JavaScript (tanpa Bootstrap).
Data disimpan di memori (List), sehingga kembali ke data awal setiap aplikasi dijalankan ulang.

## Struktur Proyek
```
src/main/java/com/portofolio/
  controller/  PageController, ApiController, GlobalExceptionHandler
  model/       Profile, Education, Skill, Project, ContactMessage
  service/     PortfolioService, ProjectService, ContactService
src/main/resources/
  templates/index.html     halaman portofolio
  static/css, static/img   CSS dan foto
  application.properties   server.port=8080
```

## Cara Menjalankan
Prasyarat: JDK 21 dan Maven.
```bash
mvn spring-boot:run
```
Buka http://localhost:8080

## Endpoint
| Metode | Endpoint | Fungsi | Status |
|---|---|---|---|
| GET | / | Halaman HTML portofolio | 200 |
| GET | /api/profile | Data profil | 200 |
| GET | /api/skills | Daftar keahlian | 200 |
| GET | /api/projects | Daftar proyek | 200 |
| GET | /api/projects/{id} | Detail satu proyek | 200 / 404 |
| POST | /api/projects | Tambah proyek | 201 / 400 |
| PUT | /api/projects/{id} | Ubah proyek | 200 / 404 |
| DELETE | /api/projects/{id} | Hapus proyek | 204 / 404 |
| POST | /api/contact | Kirim pesan kontak | 201 / 400 |

Validasi memakai `@NotBlank` dan `@Email`. Input tidak valid menghasilkan status 400 berisi JSON.

## Pengujian HTTPie
Daftar perintah dan urutan pengujian ada di `HTTPIE.md`.

## Sumber dan Pernyataan
- Kerangka kode dan desain awal dibantu oleh AI (Claude, Anthropic), kemudian saya sesuaikan dan pelajari.
- Font dari Google Fonts: Bricolage Grotesque, DM Sans, dan Caveat.
- Foto dan data diri adalah milik pribadi.
