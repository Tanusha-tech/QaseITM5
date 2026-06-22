package tests;

import com.github.javafaker.Faker;
import io.qameta.allure.Description;
import org.testng.annotations.Test;

import static com.codeborne.selenide.Condition.not;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;

public class ProjectTest extends BaseTest {

    Faker faker = new Faker();
    private final String
            LOGIN = user,
            PASSWORD = password,
            PROJECT_NAME = faker.company().name(),
            PROJECT_CODE = faker.code().isbn10();

    @Test(priority = 1)
    @Description("Создание проекта")
    public void checkCreateProject() {
        login(LOGIN, PASSWORD);
        $(byText("Create new project")).click();
        $("#project-name").setValue(PROJECT_NAME);
        $("#project-code").setValue(PROJECT_CODE);
        $(byText("Create project")).click();
        $(byText(PROJECT_NAME)).shouldBe(visible);
        open("/projects");
    }

    @Test(priority = 2)
    @Description("Удаление проекта")
    public void deleteProject() {
        login(LOGIN, PASSWORD);
        delete(PROJECT_NAME);
        open("/projects");
        $(byText(PROJECT_NAME)).shouldBe(not(visible));
    }

    public void login(String email, String password) {
        open("/login");
        $("[name=email]").setValue(email);
        $("[name=password]").setValue(password);
        $(byText("Sign in")).click();
    }

    public void delete(String projectName) {
        $(byText(projectName))
                .ancestor("tr")
                .find("button[aria-label='Open action menu']")
                .click();
        $("[data-testid=remove]").click();
        $x("//span[text()='Delete project']").click();
    }
}
