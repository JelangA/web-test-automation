Feature: Logout Functionality

Background:
    Given Pengguna telah mengakses halaman login

@logout_positif @Fadilah
Scenario: Verifikasi fungsi logout untuk role pelajar
    Given Pengguna login sebagai Pelajar dengan email "fadilah@example.com" dan password "fadilah5353"

    When Pengguna menekan tombol dropdown nama akun
    And Pengguna menekan tombol keluar

    Then Pengguna berhasil logout
    And Pengguna diarahkan ke halaman login
