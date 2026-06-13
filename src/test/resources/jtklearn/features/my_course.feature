Feature: My Course Functionality

  Background:
    Given Pengguna telah mengakses halaman login aplikasi JTK Learn
    And pengguna mengakses URL "https://polban-space.cloudias79.com/jtk-learn/"
    And pengguna belum memiliki session login aktif

  @mycourse @Fadilah
  Scenario: Memvalidasi requirement halaman "Kursus Saya" menampilkan course selesai dengan progres 100%
    When sistem menampilkan halaman login
    And pengguna mengisi field "Email" dengan "fadilah@example.com"
    And pengguna mengisi field "Password" dengan "fadilah5353"
    And pengguna menekan tombol "Masuk"
    Then sistem memvalidasi kredensial berhasil
    And pengguna diarahkan ke halaman dashboard Pelajar
    When pengguna menekan menu "Kursus Saya" pada navigasi aplikasi
    And pengguna menekan tab "Selesai" pada navigasi kursus
    Then menu Kursus Saya dapat diakses
    And URL berubah menjadi "https://polban-space.cloudias79.com/jtk-learn/my-courses"
    And tab Selesai menampilkan daftar kursus yang telah diselesaikan
    And kursus "Pengembangan Website dengan HTML, CSS, JavaScript" muncul pada daftar kursus selesai
    And progress kursus "Pengembangan Website dengan HTML, CSS, JavaScript" ditampilkan sebesar "100%"
