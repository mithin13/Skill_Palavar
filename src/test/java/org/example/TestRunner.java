package org.example;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.AfterClass;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/ChatbotEvaluation.feature",
        glue = "org.example",
        plugin = {"pretty"}
)
public class TestRunner {

    @AfterClass
    public static void afterAll() {
        ExcelReportUtil.saveReport();
        System.out.println("Chatbot Evaluation Completed!");
    }
}