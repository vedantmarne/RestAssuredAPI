package base;

import config.ConfigManager;
import factory.RequestSpecificationFactory;
import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class BaseTest {

    private static ThreadLocal<RequestSpecification> requestSpec = new ThreadLocal<>();

    @BeforeSuite
    public void setup() {
        RestAssured.baseURI = ConfigManager.get("base.url");
        requestSpec.set(RequestSpecificationFactory.buildRequestSpecification());
        System.out.println("===== Test Execution Started =====");
    }

    @AfterSuite
    public void tearDown() {
        RestAssured.reset();
        requestSpec.remove();
        System.out.println("===== Test Execution Completed =====");
    }

    public static RequestSpecification getRequestSpec() {
        return requestSpec.get();
    }
}
