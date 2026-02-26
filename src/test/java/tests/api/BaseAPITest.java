package tests.api;

import core.utils.ConfigConstants;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeClass;

public class BaseAPITest {

    protected static RequestSpecification requestSpec;

    @BeforeClass(alwaysRun = true)
    public void apiSetup(){
        requestSpec =  new RequestSpecBuilder()
                .setBaseUri(ConfigConstants.API_BASE_URL)
                .setContentType(ContentType.JSON)
                .addFilter(new RequestLoggingFilter())
                .addFilter(new ResponseLoggingFilter())
                .build();

        RestAssured.baseURI = ConfigConstants.API_BASE_URL;
    }
}
