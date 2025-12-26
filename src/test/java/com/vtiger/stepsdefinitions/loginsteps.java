package com.vtiger.stepsdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class loginsteps extends baseSteps {

    @Given("user should be on login page")
    public void user_should_be_on_login_page() {
        driver = new ChromeDriver();
        driver.get("http://localhost:100/");

    }
    @When("user enters valid credentials")
    public void user_enters_valid_credentials() {
        driver.findElement(By.name("user_name")).sendKeys("admin");
        driver.findElement(By.name("user_password")).sendKeys("admin");
        driver.findElement(By.name("Login")).click();

    }
    @Then("user should navigate to home page")
    public void user_should_navigate_to_home_page() {
        driver.findElement(By.linkText("Home")).isDisplayed();

    }


    @Then("user can see the logout option")
    public void user_can_see_the_logout_option() {
        driver.findElement(By.linkText("Logout")).isDisplayed();

    }

    @When("user enters invalid credentials")
    public void user_enters_invalid_credentials() {
        driver.findElement(By.name("user_name")).sendKeys("admin123");
        driver.findElement(By.name("user_password")).sendKeys("admin123");
        driver.findElement(By.name("Login")).click();

    }
    @Then("user should navigate to login page")
    public void user_should_navigate_to_login_page() {
        driver.findElement(By.name("Login")).isDisplayed();

    }
    @Then("user can see the error message")
    public void user_can_see_the_error_message() {
        driver.findElement(By.xpath("//*[contains(test(), 'You must specify a valid username and password')]")).isDisplayed();

    }

    @When("user enters invalid credentials userid as {string} and password as {string}")
    public void user_enters_invalid_credentials_userid_as_and_password_as(String uid, String pwd) {
        driver.findElement(By.name("user_name")).sendKeys(uid);
        driver.findElement(By.name("user_password")).sendKeys(pwd);
        driver.findElement(By.name("Login")).click();

    }

}
