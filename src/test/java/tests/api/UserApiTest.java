package tests.api;

import core.utils.ConfigConstants;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.restassured.RestAssured;
import io.restassured.module.jsv.JsonSchemaValidator;
import api.models.User;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.List;

@Epic("API Testing")
@Feature("User Management Service")
public class UserApiTest extends BaseAPITest {

    @Test(groups = {"regression", "api"})
    public void testGetSingleUser() {
        // Case: Fetch a single user and deserialize into a POJO
        User user = RestAssured.given()
                .spec(requestSpec)
                .when()
                .get(ConfigConstants.USERS_ENDPOINT + "/1")
                .then()
                .statusCode(200)
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/user-schema.json"))
                .extract()
                .as(User.class);

        Assert.assertEquals(user.getName(), "Leanne Graham", "Error: The user name does not match.");
        Assert.assertEquals(user.getUsername(), "Bret", "Error: The username does not match.");
        Assert.assertEquals(user.getAddress().getCity(), "Gwenborough", "Error: The city does not match.");
    }

    @Test(groups = {"smoke", "regression", "api"})
    public void testCreateUser() {
        // Case: Create a user object using the POJO constructor (Serialization)
        User newUserRequest = new User("Santiago", "santiago.automation", "santiago@test.com");

        User userResponse = RestAssured.given()
                .spec(requestSpec)
                .body(newUserRequest)
                .when()
                .post(ConfigConstants.USERS_ENDPOINT)
                .then()
                .statusCode(201)
                .extract()
                .as(User.class);

        Assert.assertEquals(userResponse.getName(), newUserRequest.getName(), "Error: Created name does not match.");
        Assert.assertEquals(userResponse.getUsername(), newUserRequest.getUsername(), "Error: Created username does not match.");
        Assert.assertNotNull(userResponse.getId(), "Error: User ID should not be null.");
    }

    @Test(groups = {"regression", "api"})
    public void testListUsersCount() {
        // Case: Deserialize the response into a List of POJOs
        List<User> users = RestAssured.given()
                .spec(requestSpec)
                .when()
                .get(ConfigConstants.USERS_ENDPOINT)
                .then()
                .statusCode(200)
                .extract()
                .jsonPath().getList(".", User.class);

        Assert.assertEquals(users.size(), 10, "Error: The list should contain exactly 10 users.");
        Assert.assertEquals(users.get(0).getName(), "Leanne Graham", "Error: The first user name is incorrect.");
    }
}