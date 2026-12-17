package utilities;


	import java.io.File;
	import java.lang.reflect.Field;
	import java.nio.file.Files;
	import java.nio.file.Path;
	import java.nio.file.Paths;
	import java.nio.file.StandardCopyOption;
	import java.text.SimpleDateFormat;
	import java.util.Arrays;
	import java.util.Date;

	import org.openqa.selenium.OutputType;
	import org.openqa.selenium.TakesScreenshot;
	import org.openqa.selenium.WebDriver;
	import org.testng.ITestListener;
	import org.testng.ITestResult;

	public class ScreenshotListener implements ITestListener {

	    @Override
	    public void onTestFailure(ITestResult result) {

	        WebDriver driver = getDriver(result.getInstance());

	        if (driver == null) {
	            System.out.println("No WebDriver found in " + result.getTestClass().getName()
	                    + " - screenshot skipped.");
	            return;
	        }

	        try {
	            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

	            String className = result.getTestClass().getRealClass().getSimpleName();
	            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss_SSS").format(new Date());

	            // Data provider runs one method many times, so include the parameters
	            String params = Arrays.toString(result.getParameters());
	            if (params.length() > 50) {
	                params = params.substring(0, 50);
	            }

	            String fileName = (className + "_" + result.getName() + "_" + params + "_" + timestamp + ".png")
	                    .replaceAll("[^a-zA-Z0-9._-]", "_");

	            // screenshots/<ClassName>/<file>.png
	            Path destDir = Paths.get(System.getProperty("user.dir"), "screenshots", className);
	            Files.createDirectories(destDir);

	            Path dest = destDir.resolve(fileName);
	            Files.copy(src.toPath(), dest, StandardCopyOption.REPLACE_EXISTING);

	            System.out.println("Screenshot saved: " + dest);

	        } catch (Exception e) {
	            System.out.println("Could not capture screenshot: " + e.getMessage());
	        }
	    }

	    // Looks for a field named "driver" in the test class (and its parent classes)
	    private WebDriver getDriver(Object testInstance) {
	        Class<?> clazz = testInstance.getClass();

	        while (clazz != null) {
	            try {
	                Field field = clazz.getDeclaredField("driver");
	                field.setAccessible(true);
	                Object value = field.get(testInstance);
	                if (value instanceof WebDriver) {
	                    return (WebDriver) value;
	                }
	            } catch (NoSuchFieldException e) {
	                // not in this class, check the parent
	            } catch (IllegalAccessException e) {
	                return null;
	            }
	            clazz = clazz.getSuperclass();
	        }
	        return null;
	    }
	}


