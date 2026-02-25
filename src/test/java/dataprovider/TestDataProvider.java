package dataprovider;

import com.fasterxml.jackson.databind.ObjectMapper;
import models.request.TestData;
import org.testng.annotations.DataProvider;

import java.io.InputStream;

public class TestDataProvider {

    @DataProvider(name = "createUserData")
    public Object[][] createUserData() {

        try {
            ObjectMapper mapper = new ObjectMapper();

            InputStream inputStream =
                    getClass().getClassLoader()
                            .getResourceAsStream("testdata.json");

            TestData testData =
                    mapper.readValue(inputStream, TestData.class);

            return new Object[][]{
                    {
                            testData.getData().getTotal(),
                            testData.getData().getStatus()
                    }
            };

        } catch (Exception e) {
            throw new RuntimeException("Failed to read JSON file", e);
        }
    }
}
