package factory;

import config.ConfigManager;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.config.HttpClientConfig;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import static io.restassured.config.RestAssuredConfig.config;

public class RequestSpecificationFactory {

    public static RequestSpecification buildRequestSpecification() {

        return new RequestSpecBuilder()
                .setContentType(ContentType.JSON)
                .addHeader("Accept", "application/json")
                .addHeader("x-api-key", ConfigManager.get("api.key"))
                .log(LogDetail.ALL)
                .setConfig(config()
                        .httpClient(HttpClientConfig.httpClientConfig()
                                .setParam("http.connection.timeout", 5000)
                                .setParam("http.socket.timeout", 5000)))
                .build();
    }
}
