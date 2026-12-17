package dependencyandGrouping;



import org.testng.annotations.Test;

public class Class2 {

    @Test(groups = {"sanity"})
    public void dashboardTest() {
        System.out.println("Class2 - Dashboard Test - Sanity");
    }
}
