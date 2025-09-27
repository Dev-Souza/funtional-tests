package br.ks.kauansouza.tasks.functional;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TasksTest {

    public WebDriver acessarAplicacao() {
        WebDriver driver = new ChromeDriver();
        driver.navigate().to("http://localhost:8001/tasks/");
        new WebDriverWait(driver, Duration.ofSeconds(10));
        return driver;
    }

    @Test
    public void deveSalvarComSucesso() {
        WebDriver driver = acessarAplicacao();
        try {
            // clicar em Add Todo
            driver.findElement(By.id("addTodo")).click();

            // escrever descricao
            driver.findElement(By.id("task")).sendKeys("Teste Via Selenium");

            // escrever data
            driver.findElement(By.id("dueDate")).sendKeys("12/12/2025");

            // clicar em salvar
            driver.findElement(By.id("saveButton")).click();
        } finally {
            driver.quit();
        }
    }
}
