Feature: Login Functionality

Background:
    Given Pengguna telah mengakses halaman login aplikasi JTK Learn
    And pengguna mengakses URL "https://polban-space.cloudias79.com/jtk-learn/"
    And pengguna belum memiliki session login aktif

@login_positif @Fadilah
Scenario: Memverifikasi login berhasil sebagai Pelajar
    Given Pengguna telah mengakses halaman login aplikasi JTK Learn
    And pengguna mengakses URL "https://polban-space.cloudias79.com/jtk-learn/"
    And pengguna belum memiliki session login aktif

    When sistem menampilkan halaman login
    And pengguna mengisi field "Email" dengan "fadilah@example.com"
    And pengguna mengisi field "Password" dengan "fadilah5353"
    And pengguna menekan tombol "Masuk"

    Then sistem memvalidasi kredensial berhasil
    And pengguna diarahkan ke halaman dashboard Pelajar
    And halaman menampilkan nama atau profil pengguna Pelajar
    And menu navigasi menampilkan
    And tidak ada pesan error yang muncul
    And URL berubah menjadi "https://polban-space.cloudias79.com/jtk-learn/dashboard-pelajar"
