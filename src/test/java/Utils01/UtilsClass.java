package Utils01;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class UtilsClass {

	// public WebDriver driver;

	public String ExcelsheetName;
	public static ExtentReports extent;
	public String testName, testDescription, testAuthor, testCategory;
	public static ExtentTest test;

//reusable for common codes

	public static WebDriver driver;

	public void browser(String url, String browser) {

		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equalsIgnoreCase("edge")) {

			driver = new EdgeDriver();
		} else if (browser.equalsIgnoreCase("firefox")) {

			driver = new FirefoxDriver();
		} else {
			driver = new ChromeDriver();
		}

		driver.manage().window().maximize();
		driver.get(url);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}

	public void browserclose() {

		driver.close();
	}

	public void visibilityOfEIement(WebElement ele) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(ele));

	}

	public void sendKeysMethod(WebElement ele, String input) {
		ele.sendKeys(input);
	}
	
	 // Add the alert handler here
    public void handlePossibleAlert() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();
            System.out.println("Handled unexpected alert after login.");
        } catch (Exception e) {
            // No alert present, continue
        }
    }

	public static Object[][] readExcel(String ExcelsheetName) throws Exception {

		// Open the Workbook
		XSSFWorkbook book = new XSSFWorkbook(
				"C:\\Users\\hry98\\eclipse-workspace\\GuviMiniProject3_Swag Labs\\src\\test\\resources\\TestDataJam\\GuviPR3_SwagLabs.xlsx");

		// Open the Sheet
		XSSFSheet sheet = book.getSheet(ExcelsheetName);

		// Get the no. of rows
		int rowCount = sheet.getPhysicalNumberOfRows();

		// Set the column count automatically
		int columnCount = sheet.getRow(0).getPhysicalNumberOfCells();

		// Create 2D array
		Object[][] data = new Object[rowCount - 1][columnCount];

		// Get into each row
		for (int i = 1; i < rowCount; i++) { // give i =1 for skip the header in the excel sheet

			XSSFRow row = sheet.getRow(i);

			// get into the column
			for (int j = 0; j < columnCount; j++) {

// even the cell has blank values,this  code will change to blank string, this will help us to check  the empty username,password test scenarios
				XSSFCell cell = row.getCell(j, XSSFRow.MissingCellPolicy.RETURN_BLANK_AS_NULL);

				if (cell == null) {
					data[i - 1][j] = "";
				} else {
					// data[i - 1][j] =cell.getStringCellValue();
					switch (cell.getCellType()) {
					case STRING:
						String value = cell.getStringCellValue().trim();
						data[i - 1][j] = value.equalsIgnoreCase("null") ? null : value;
						break;
					case NUMERIC:
						data[i - 1][j] = cell.getNumericCellValue();
						break;
					case BOOLEAN:
						data[i - 1][j] = cell.getBooleanCellValue();
						break;
					default:
						data[i - 1][j] = null;
					}
				}
			}
		}

		book.close();

		return data;

	}

	public static String screenShot(String name) throws IOException {

		String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
		String path = "C:\\Users\\hry98\\eclipse-workspace\\GuviMiniProject3_Swag Labs\\src\\test\\resources\\Snaps\\" + name
				+ timestamp + ".png";
		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		File dest = new File(path);
		FileUtils.copyFile(src, dest);
		return path;
	}

}
