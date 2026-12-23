REM Perintah Pengujian HTTPie
REM Cek instalasi: py -m httpie --version. Jalankan aplikasi dulu (mvn spring-boot:run).
REM Gunakan --print=HhBb agar tampil perintah, request header, request body, response header/status, dan response body.
REM Setiap perintah di-screenshot sendiri (untuk halaman HTML /, sertakan juga screenshot browser).
REM Data disimpan di memori aplikasi tanpa MySQL.


1. Membaca data
py -m httpie --print=HhBb GET localhost:8080/
py -m httpie --print=HhBb GET localhost:8080/api/profile
py -m httpie --print=HhBb GET localhost:8080/api/skills
py -m httpie --print=HhBb GET localhost:8080/api/skills/1
py -m httpie --print=HhBb GET localhost:8080/api/projects
py -m httpie --print=HhBb GET localhost:8080/api/projects/1
py -m httpie --print=HhBb GET localhost:8080/api/contact
py -m httpie --print=HhBb GET localhost:8080/api/contact/1


2. Tambah, ubah, hapus skills (ikuti urutan ini)
py -m httpie --print=HhBb POST localhost:8080/api/skills nama="Docker" level:=75
py -m httpie --print=HhBb PUT localhost:8080/api/skills/6 nama="Desain Grafis ^& UI" level:=70
py -m httpie --print=HhBb DELETE localhost:8080/api/skills/6
py -m httpie --print=HhBb GET localhost:8080/api/skills/6

3. Tambah, ubah, hapus projects (ikuti urutan ini)
py -m httpie --print=HhBb POST localhost:8080/api/projects judul="Sistem Absensi" deskripsi="Absensi berbasis web" teknologi="Spring Boot"
py -m httpie --print=HhBb PUT localhost:8080/api/projects/4 judul="Judul Baru" deskripsi="Diperbarui" teknologi="Java"
py -m httpie --print=HhBb DELETE localhost:8080/api/projects/4
py -m httpie --print=HhBb GET localhost:8080/api/projects/4

4. Tambah, ubah, hapus contact (ikuti urutan ini)
py -m httpie --print=HhBb POST localhost:8080/api/contact nama="Dadi" email="Dadiaa@gmail.com" pesan="Hayolohhh"
py -m httpie --print=HhBb GET localhost:8080/api/contact
py -m httpie --print=HhBb GET localhost:8080/api/contact/1
py -m httpie --print=HhBb PUT localhost:8080/api/contact/2 nama="Budi Santoso" email="budi.s@example.com" pesan="Halo revisi"
py -m httpie --print=HhBb DELETE localhost:8080/api/contact/2
py -m httpie --print=HhBb GET localhost:8080/api/contact/2

5. Kasus gagal
py -m httpie --print=HhBb GET localhost:8080/api/skills/999
py -m httpie --print=HhBb POST localhost:8080/api/skills nama="" level:=150
py -m httpie --print=HhBb PUT localhost:8080/api/skills/999 nama="X" level:=50
py -m httpie --print=HhBb DELETE localhost:8080/api/skills/999
py -m httpie --print=HhBb GET localhost:8080/api/projects/999
py -m httpie --print=HhBb POST localhost:8080/api/projects judul="" deskripsi="" teknologi=""
py -m httpie --print=HhBb PUT localhost:8080/api/projects/999 judul="X" deskripsi="Y" teknologi="Z"
py -m httpie --print=HhBb DELETE localhost:8080/api/projects/999
py -m httpie --print=HhBb GET localhost:8080/api/contact/999
py -m httpie --print=HhBb POST localhost:8080/api/contact nama="" email="salah" pesan=""
py -m httpie --print=HhBb PUT localhost:8080/api/contact/999 nama="X" email="x@example.com" pesan="Y"
py -m httpie --print=HhBb DELETE localhost:8080/api/contact/999

REM Hasil yang diharapkan:
REM GET 200 | POST 201 | PUT 200 | DELETE 204 | id 999 atau id terhapus 404 | input kosong atau salah 400


cara commit ke github :
buka pom.xml
lalu buka terminal klik new terminal
lalu tulis :
cd portofolio
git status
git add .
git commit -m "CRUD lengkap skill, project, contact"
git push
