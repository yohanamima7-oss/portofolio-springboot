# Perintah Pengujian HTTPie
Cek instalasi: `http --version`. Jalankan aplikasi dulu (`mvn spring-boot:run`).
Gunakan `-v` agar tampil perintah, status, header, dan body. Setiap perintah di-screenshot sendiri.

## 1. Membaca data
```
http --print=hb GET :8080/
http -v GET :8080/api/profile
http -v GET :8080/api/skills
http -v GET :8080/api/projects
http -v GET :8080/api/projects/1
```
## 2. Tambah, ubah, hapus (ikuti urutan ini)
```
http -v POST :8080/api/projects judul="Sistem Absensi" deskripsi="Absensi berbasis web" teknologi="Spring Boot"
http -v PUT :8080/api/projects/1 judul="Judul Baru" deskripsi="Diperbarui" teknologi="Java"
http -v DELETE :8080/api/projects/4
http -v GET :8080/api/projects/4
http -v POST :8080/api/contact nama="Budi" email="budi@example.com" pesan="Halo"
```
Proyek baru dari POST mendapat id 4, jadi DELETE dilakukan pada id 4. GET id 4 sesudahnya harus 404.

## 3. Kasus gagal
```
http -v GET :8080/api/projects/999
http -v POST :8080/api/contact nama="" email="salah" pesan=""
http -v POST :8080/api/projects judul="" deskripsi="" teknologi=""
http -v PUT :8080/api/projects/999 judul="X" deskripsi="Y" teknologi="Z"
http -v DELETE :8080/api/projects/999
```
## Hasil yang diharapkan
GET 200 | POST projects 201 | PUT 200 | DELETE 204 | POST contact 201 | id 999 atau id terhapus 404 | input kosong atau salah 400
