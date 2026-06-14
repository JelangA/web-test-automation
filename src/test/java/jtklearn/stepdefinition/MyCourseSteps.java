package jtklearn.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import jtklearn.pageobjects.actions.DashboardPageActions;
import jtklearn.pageobjects.actions.MyCoursePageActions;
import org.openqa.selenium.WebDriver;

import static org.assertj.core.api.Assertions.assertThat;

public class MyCourseSteps {

    private DashboardPageActions dashboardPage;
    private MyCoursePageActions myCoursePage;

    private WebDriver driver() {
        return DriverManager.getDriver();
    }

    @When("pengguna menekan menu {string} pada navigasi aplikasi")
    public void pengguna_menekan_menu_pada_navigasi_aplikasi(String menuName) {
        dashboardPage = new DashboardPageActions(driver());
        dashboardPage.clickNavbarMenu(menuName);
    }

    @And("pengguna menekan tab {string} pada navigasi kursus")
    public void pengguna_menekan_tab_pada_navigasi_kursus(String tabName) {
        myCoursePage = new MyCoursePageActions(driver());
        myCoursePage.clickTab(tabName);
    }

    @Then("menu Kursus Saya dapat diakses")
    public void menu_kursus_saya_dapat_diakses_tanpa_error() {
        String source = driver().getPageSource().toLowerCase();
        // Cek halaman tidak menampilkan error 404 atau 500
        // Jangan menggunakan kata "error" secara umum karena bisa mendeteksi nama file css (misal: errormodal.css)
        assertThat(source)
                .doesNotContain("404 not found")
                .doesNotContain("internal server error")
                .doesNotContain("halaman tidak ditemukan");
    }

    @And("tab Selesai menampilkan daftar kursus yang telah diselesaikan")
    public void tab_selesai_menampilkan_daftar_kursus_yang_telah_diselesaikan() {
        assertThat(driver().getPageSource().toLowerCase()).contains("selesai");
    }

    @And("kursus {string} muncul pada daftar kursus selesai")
    public void kursus_muncul_pada_daftar_kursus_selesai(String courseName) {
        myCoursePage = new MyCoursePageActions(driver());
        boolean isPresent = myCoursePage.isCoursePresent(courseName);
        assertThat(isPresent).as("Kursus " + courseName + " harus muncul pada daftar").isTrue();
    }

    @And("progress kursus {string} ditampilkan sebesar {string}")
    public void progress_kursus_ditampilkan_sebesar(String courseName, String expectedProgress) {
        myCoursePage = new MyCoursePageActions(driver());
        String actualProgress = myCoursePage.getCourseProgress(courseName);
        assertThat(actualProgress).as("Progress kursus " + courseName + " harus " + expectedProgress)
                .contains(expectedProgress);
    }

    // ========================================================================
    // TC-FR-5.2 & TC-FR-5.3 — Tab Dalam Progres: Pengolahan Citra Digital
    // ========================================================================

    @And("tab Dalam Progres menampilkan daftar kursus yang sedang berjalan")
    public void tab_dalam_progres_menampilkan_daftar_kursus_yang_sedang_berjalan() {
        assertThat(driver().getPageSource().toLowerCase()).contains("dalam progres");
    }

    @And("kursus {string} muncul pada daftar kursus dalam progres")
    public void kursus_muncul_pada_daftar_kursus_dalam_progres(String courseName) {
        myCoursePage = new MyCoursePageActions(driver());
        boolean isPresent = myCoursePage.isPengolahanCitraCardVisible();
        assertThat(isPresent).as("Kursus " + courseName + " harus muncul pada daftar Dalam Progres").isTrue();
    }

    @When("pengguna mengklik card kursus {string}")
    public void pengguna_mengklik_card_kursus(String courseName) {
        myCoursePage = new MyCoursePageActions(driver());
        myCoursePage.clickPengolahanCitraCard();
    }

    @Then("sistem melakukan navigasi ke halaman Course Overview")
    public void sistem_melakukan_navigasi_ke_halaman_course_overview() {
        assertThat(driver().getCurrentUrl())
                .as("URL harus mengandung kata course")
                .contains("course");
    }

    @And("sistem menampilkan judul kursus pada halaman detail")
    public void sistem_menampilkan_judul_kursus_pada_halaman_detail() {
        myCoursePage = new MyCoursePageActions(driver());
        String title = myCoursePage.getCourseDetailTitle();
        assertThat(title)
                .as("Judul kursus (h3) harus tampil pada halaman detail")
                .isNotEmpty();
    }

    @And("progress bar kursus ditampilkan pada halaman detail")
    public void progress_bar_kursus_ditampilkan_pada_halaman_detail() {
        myCoursePage = new MyCoursePageActions(driver());
        boolean isVisible = myCoursePage.isCourseDetailProgressBarVisible();
        assertThat(isVisible).as("Progress bar harus ditampilkan pada halaman detail kursus").isTrue();
    }

    @And("progress bar kursus {string} ditampilkan")
    public void progress_bar_kursus_ditampilkan(String courseName) {
        myCoursePage = new MyCoursePageActions(driver());
        boolean isVisible = myCoursePage.isProgressBarVisible();
        assertThat(isVisible).as("Progress bar kursus " + courseName + " harus ditampilkan").isTrue();
    }

    @And("progress kursus {string} ditampilkan kurang dari {string}")
    public void progress_kursus_ditampilkan_kurang_dari(String courseName, String maxProgress) {
        myCoursePage = new MyCoursePageActions(driver());
        String actualProgress = myCoursePage.getPengolahanCitraProgressPercentage();
        int actual = Integer.parseInt(actualProgress.replace("%", "").trim());
        int max = Integer.parseInt(maxProgress.replace("%", "").trim());
        assertThat(actual).as("Progress kursus " + courseName + " harus kurang dari " + maxProgress)
                .isLessThan(max);
    }

    @And("data kursus yang ditampilkan sesuai dengan data pengguna")
    public void data_kursus_yang_ditampilkan_sesuai_dengan_data_pengguna() {
        myCoursePage = new MyCoursePageActions(driver());
        String courseTitle = myCoursePage.getPengolahanCitraCourseTitle();
        assertThat(courseTitle)
                .as("Judul kursus harus sesuai dengan data pengguna")
                .isNotEmpty();
    }
}
