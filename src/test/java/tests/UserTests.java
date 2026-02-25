package tests;

import base.BaseTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.testng.AllureTestNg;
import io.restassured.response.Response;
import models.request.TestData;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import services.UserService;
import listeners.TestListener;
import dataprovider.TestDataProvider;
import utils.ResponseValidator;

@Listeners(TestListener.class)
public class UserTests extends BaseTest {

    private final UserService service = new UserService();

    @Test
    @Epic("User API")
    @Feature("Create User")
    @Severity(SeverityLevel.CRITICAL)

    public void validateGetUsers() {

        Response response = service.getUsers();

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateResponseTime(response, 3000);
    }

    @Test(dataProvider = "createUserData",
            dataProviderClass = TestDataProvider.class)
    @Epic("User API")
    @Feature("Create User")
    @Severity(SeverityLevel.CRITICAL)
    public void validateCreateUser(int total, String status) {

        TestData testData = new TestData();
        TestData.Data data = new TestData.Data();

        data.setTotal(total);
        data.setStatus(status);
        testData.setData(data);

        Response response = service.createUser(testData);

        ResponseValidator.validateStatusCode(response, 201);
        ResponseValidator.validateResponseTime(response, 3000);
    }

    @Test(dataProvider = "createUserData",
            dataProviderClass = TestDataProvider.class)
    @Epic("User API")
    @Feature("Delete User")
    @Severity(SeverityLevel.CRITICAL)
    public void validateDeleteUser(int total, String status) {

        // 🔹 Create user first
        TestData testData = new TestData();
        TestData.Data data = new TestData.Data();

        data.setTotal(total);
        data.setStatus(status);
        testData.setData(data);

        Response createResponse = service.createUser(testData);

        ResponseValidator.validateStatusCode(createResponse, 201);

        // 🔹 Extract ID dynamically
        String userId = service.extractId(createResponse);

        // 🔹 Delete created user
        Response deleteResponse = service.deleteUser(userId);

        ResponseValidator.validateStatusCode(deleteResponse, 204);
        ResponseValidator.validateResponseTime(deleteResponse, 3000);
    }


    @Test(dataProvider = "createUserData",
            dataProviderClass = TestDataProvider.class)
    @Epic("User API")
    @Feature("Update User")
    @Severity(SeverityLevel.CRITICAL)
    public void validateUpdateUser(int total, String status) {

        // 🔹 Create User First
        TestData createData = new TestData();
        TestData.Data data = new TestData.Data();
        data.setTotal(total);
        data.setStatus(status);
        createData.setData(data);

        Response createResponse = service.createUser(createData);
        ResponseValidator.validateStatusCode(createResponse, 201);

        String userId = service.extractId(createResponse);

        // 🔹 Prepare Updated Data
        TestData updateData = new TestData();
        TestData.Data update = new TestData.Data();
        update.setTotal(100);
        update.setStatus("updated");
        updateData.setData(update);

        // 🔹 Perform PUT
        Response updateResponse = service.updateUser(userId, updateData);

        ResponseValidator.validateStatusCode(updateResponse, 200);
        ResponseValidator.validateResponseTime(updateResponse, 3000);
    }

    @Test(dataProvider = "createUserData",
            dataProviderClass = TestDataProvider.class)
    @Epic("User API")
    @Feature("Patch User")
    @Severity(SeverityLevel.CRITICAL)
    public void validatePatchUser(int total, String status) {

        // 🔹 Create User First
        TestData createData = new TestData();
        TestData.Data data = new TestData.Data();
        data.setTotal(total);
        data.setStatus(status);
        createData.setData(data);

        Response createResponse = service.createUser(createData);
        ResponseValidator.validateStatusCode(createResponse, 201);

        String userId = service.extractId(createResponse);

        // 🔹 Partial Update
        TestData patchData = new TestData();
        TestData.Data patch = new TestData.Data();
        patch.setStatus("patched");  // Only updating status
        patchData.setData(patch);

        // 🔹 Perform PATCH
        Response patchResponse = service.patchUser(userId, patchData);

        ResponseValidator.validateStatusCode(patchResponse, 200);
        ResponseValidator.validateResponseTime(patchResponse, 3000);
    }


}
