package Utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil {
    public static String takeScreenshot(WebDriver driver,String testName){

        //Target the testoutput folder
        String screenshotDirPath = System.getProperty("user.dir") + "/test-output/screenshots/";

        //Create folder if not present
        File directory = new File(screenshotDirPath);
        if(!directory.exists()){
            directory.mkdir();
        }

        //Take screenshot
        TakesScreenshot ts = (TakesScreenshot) driver;
        File scrFile = ts.getScreenshotAs(OutputType.FILE);

        //Create screenshot file name
        String time = new SimpleDateFormat("dd-MM-yyyy-hh-mm-ss-aa").format(new Date());
        String filePath = screenshotDirPath + testName + "_" + time + ".png";

        File DestFile = new File(filePath);

        try {
            FileUtils.copyFile(scrFile, DestFile);
            //FileHandler.copy(scrFile, DestFile); //use this if FileUtils doesn't work
        } catch (IOException e) {
            e.printStackTrace();
        }
        return filePath;

    }
}
