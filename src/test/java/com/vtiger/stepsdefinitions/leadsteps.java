package com.vtiger.stepsdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;
import java.util.Map;

public class leadsteps extends baseSteps {


    @Given("user need to click on new lead link and fill the mandatory fields and save")
    public void user_need_to_click_on_new_lead_link_and_fill_the_mandatory_fields_and_save(io.cucumber.datatable.DataTable dataTable) {
        List<Map<String, String>> dt = dataTable.asMaps(String.class, String.class);
        for (int i=0; i<dt.size(); i++)
        {
            driver.findElement(By.linkText("New Lead")).click();
            driver.findElement(By.name("lastname")).sendKeys(dt.get(i).get("lastname"));
            driver.findElement(By.name("company")).sendKeys(dt.get(i).get("company"));
            driver.findElement(By.name("button")).click();
        }

    }
    @Then("clicks on logout and close the browser")
    public void clicks_on_logout_and_close_the_browser() {
    }
}
