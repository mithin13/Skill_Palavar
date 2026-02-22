package org.example;

import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class ChatbotSteps {

    WebDriver driver;
    WebDriverWait wait;

    long startTime;
    long responseTime;

    String query;
    String actualResponse;

    @Given("the user is on the chatbot homepage")
    public void openHomePage() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String filePath = System.getProperty("user.dir") + "/chatbot.html";
        driver.get("file:///" + filePath);
    }

    @When("the user types {string} into the chat input")
    public void userTypes(String message) {
        query = message;
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("chat-input")));
        input.sendKeys(message);
    }

    @When("the user clicks the send button")
    public void clickSend() {
        WebElement button = driver.findElement(By.id("send-btn"));
        startTime = System.currentTimeMillis();
        button.click();
    }

    @Then("the chatbot should respond within {int} seconds")
    public void validateResponseTime(Integer seconds) {

        WebElement response = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("(//div[@class='bot-message'])[last()]")
                )
        );

        responseTime = (System.currentTimeMillis() - startTime) / 1000;
        actualResponse = response.getText();

        String responsiveness = responseTime <= seconds ? "PASS" : "FAIL";

        ExcelReportUtil.writeResult(query,
                "Time <= " + seconds,
                actualResponse,
                responseTime,
                responsiveness,
                "Pending");

        Assert.assertTrue(responseTime <= seconds);
    }

    @Then("the response should contain {string}")
    public void validateAccuracy(String expectedText) {

        boolean accuracyResult = actualResponse.contains(expectedText);
        String accuracy = accuracyResult ? "PASS" : "FAIL";

        ExcelReportUtil.writeResult(query,
                expectedText,
                actualResponse,
                responseTime,
                "Checked Above",
                accuracy);

        Assert.assertTrue(accuracyResult);
        driver.quit();
    }

    @Then("the response should contain {string} or {string}")
    public void validateAccuracyEither(String text1, String text2) {

        boolean accuracyResult =
                actualResponse.contains(text1) ||
                        actualResponse.contains(text2);

        String accuracy = accuracyResult ? "PASS" : "FAIL";

        ExcelReportUtil.writeResult(query,
                text1 + " OR " + text2,
                actualResponse,
                responseTime,
                "Checked Above",
                accuracy);

        Assert.assertTrue(accuracyResult);
        driver.quit();
    }
}