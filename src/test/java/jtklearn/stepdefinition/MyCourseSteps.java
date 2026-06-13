package jtklearn.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import jtklearn.pageobjects.actions.DashboardPageActions;
import jtklearn.pageobjects.actions.MyCoursePageActions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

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
        // Just checking if we are on the completed tab visually or if courses are
        // displayed.
        // We will assert the specific course in the next step.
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
}
