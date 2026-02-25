package utils;

import io.restassured.response.Response;
import org.testng.Assert;

public class ResponseValidator {

    public static void validateStatusCode(Response response, int expectedCode) {
        Assert.assertEquals(response.getStatusCode(), expectedCode,
                "Status Code Mismatch!");
    }

    public static void validateResponseTime(Response response, long maxTime) {
        Assert.assertTrue(response.getTime() <= maxTime,
                "Response Time Exceeded!");
    }
}
