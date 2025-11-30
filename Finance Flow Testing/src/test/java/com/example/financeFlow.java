package com.example;
import com.beust.ah.A;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;
import java.util.List;
import java.util.function.Function;
public class financeFlow extends DriverSetup {
    @Test
    public void testBrowserTask() throws InterruptedException{
        driver.get("http://127.0.0.1/TEST%20BRANCH/");
        Thread.sleep(2000);

        driver.manage().window().maximize();

        //Landing page

        clickFunction("//a[normalize-space()='Services']"); //Services Button hover
        clickFunction("//body//header//div//nav//ul//li//a[@href='#about'][normalize-space()='About Us']"); //About Us Button hover
        clickFunction("//a[normalize-space()='Features']"); //Features Button hover
        clickFunction("//a[normalize-space()='Home']");


        WebElement Element = driver.findElement(By.xpath("(//a[normalize-space()='Create Free Account'])[1]"));
        Actions actions = new Actions(driver);
        actions.scrollToElement(Element).build().perform();
        Thread.sleep(1000);
        clickFunction("//button[@id='login-button']");

        //Login Page
        inputFunction("mashrur157", "//input[@id='username']");//Username Field
        inputFunction("mashrur157", "//input[@id='password']");//Username Field
        clickFunction("//span[normalize-space()='Remember me']");
        clickFunction("//button[@type='submit']");

        //Dashboard
        //clickFunction("//a[normalize-space()='Dashboard']");        //Go to Dashboard

        //Income Page: Total Paycheck
        clickFunction("//body/div[@class='sidebar']/p[3]/a[1]");
        inputFunction("Freelance","(//input[@id='source'])[1]");
        inputFunction("200","//input[@id='income']");
        inputFunction("2222025","//input[@id='incomeDate']");
        clickFunction("//input[@value='Add Income']");
        Thread.sleep(1000);

        //Recurring Income
        clickFunction("//input[@id='recurringSource']");
        inputFunction("Salary","//input[@id='recurringSource']");
        inputFunction("1500","//input[@id='recurringAmount']");
        inputFunction("2222025","//input[@id='recurringDate']");
        clickFunction("//input[@value='Add Recurring Income']");
        Thread.sleep(1000);

        actions.scrollToElement(driver.findElement(By.xpath("//div[@id='SideHustleTable']//th[contains(text(),'Source')]"))).build().perform();
        //Side Hustle
        clickFunction("//input[@id='sideHustleSource']");
        inputFunction("Profit","//input[@id='sideHustleSource']");
        inputFunction("300","//input[@id='sideHustleAmount']");
        inputFunction("2222025","//input[@id='sideHustleDate']");
        clickFunction("//input[@value='Add Side Hustle Income']");
        Thread.sleep(1000);

        clickFunction("//button[@class='delete-btn']");

        Thread.sleep(1000);

        clickFunction("//a[normalize-space()='Expense']");

        //Expense Page:
        inputFunction("150", "//input[@id='expense']");
        dropDown(4, "//select[@id='category']");
        inputFunction("Electricity Bill", "//input[@id='description']");
        inputFunction("2222025","//input[@id='expenseDate']");
        clickFunction("//input[@value='Add Expense']");

        Thread.sleep(1000);

        //2nd entry
        inputFunction("400", "//input[@id='expense']");
        dropDown(2, "//select[@id='category']");
        inputFunction("Plane Fare", "//input[@id='description']");
        inputFunction("2222025","//input[@id='expenseDate']");
        clickFunction("//input[@value='Add Expense']");

        Thread.sleep(1000);
        clickFunction("//button[@class='action-btn delete-btn']");

        //add new category
        actions.scrollToElement(driver.findElement(By.xpath("//button[@id='addCategoryBtn']"))).build().perform();
        clickFunction("//button[@id='addCategoryBtn']");
        inputFunction("Subscriptions", "//input[@id='categoryName']");
        inputFunction("100","//input[@id='categoryLimit']");
        clickFunction("//button[@type='submit']");

        clickFunction("//a[normalize-space()='Debt Tracking']");

        //Debt Tracking
        inputFunction("John", "//input[@id='debtSource']");
        inputFunction("2500", "//input[@id='loanAmount']");
        inputFunction("5", "//input[@id='interestRate']");
        inputFunction("500", "//input[@id='monthlyPayment']");
        clickFunction("//input[@value='Add Debt']");
        Thread.sleep(100);
        clickFunction("//button[@class='btn-primary payoff-btn']");
        clickFunction("//span[@id='closePayoffModal']");
        clickFunction("//button[@class='btn-primary clear-btn']");

        clickFunction("//a[normalize-space()='Bill Reminders']");

        //Bill Reminders Page
        inputFunction("Gas Bill", "//input[@id='billName']");
        inputFunction("120", "//input[@id='billAmount']");
        inputFunction("25052025", "//input[@id='dueDate']");
        dropDown(1,"//select[@id='billCategory']");
        clickFunction("//input[@id='autoPay']");
        clickFunction("//input[@value='Add Bill']");

        actions.scrollToElement(driver.findElement(By.xpath("//div[normalize-space()='31']"))).build().perform();
        Thread.sleep(2000);

        clickFunction("//a[normalize-space()='Savings Goals']");

        //Savings Goals
        clickFunction("//button[@class='add-goal-btn']");
        inputFunction("College Savings","//input[@id='goalName']");
        inputFunction("8000", "//input[@id='targetAmount']");
        inputFunction("1200", "//input[@id='currentAmount']");
        inputFunction("2222026","//input[@id='targetDate']");
        dropDown(5,"//select[@id='category']");
        inputFunction("400", "//input[@id='monthlyContribution']");
        clickFunction("//button[@type='submit']");
        Thread.sleep(1000);

        clickFunction("//a[normalize-space()='Log Out']");


    }

    public void hoverFunction(String url) throws InterruptedException {
        WebElement hover = driver.findElement(By.xpath(url));
        Actions actions = new Actions(driver);
        actions.moveToElement(hover).perform();
        Thread.sleep(1000);
    }

    public void clickFunction(String url) throws InterruptedException {
        WebElement click = driver.findElement(By.xpath(url));
        click.click();
        Thread.sleep(1000);
    }

    public void inputFunction(String text, String url) throws InterruptedException {
        WebElement textField = driver.findElement(By.xpath(url));
        textField.sendKeys(text);
        Thread.sleep(1000);
    }

    public void dropDown(int num, String url) throws InterruptedException  {
        WebElement selectElement = driver.findElement(By.xpath(url));
        Select select = new Select(selectElement);

        selectElement.click();
        Thread.sleep(1000);
        select.selectByIndex(num);
    }
}
