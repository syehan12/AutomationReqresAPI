package org.example.tests;

import io.restassured.response.Response;
import org.example.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;

public class UsersByIdApiTest extends BaseApiTest {

    @Test
    public void getExistingUserShouldReturn200AndValidData() {
        int userId = ConfigReader.getInt("valid.user.id");
        String expectedDomain = ConfigReader.get("expected.email.domain");
        String endpoint = ConfigReader.get("user.by.id.endpoint");

        given()
                .spec(reqSpec)
                .pathParam("userId", userId)
                .when()
                .get(endpoint)
                .then()
                .statusCode(200)
                .body("data.id", equalTo(userId))
                .body("data.email", containsString(expectedDomain));
    }

    @Test
    public void getNonExistentUserShouldReturn404AndEmptyJson() {
        int userId = ConfigReader.getInt("invalid.user.id");
        String endpoint = ConfigReader.get("user.by.id.endpoint");

        Response response = given()
                .spec(reqSpec)
                .pathParam("userId", userId)
                .when()
                .get(endpoint)
                .then()
                .statusCode(404)
                .extract()
                .response();

        Map<?, ?> bodyMap = response.as(Map.class);
        Assert.assertTrue(bodyMap.isEmpty(), "Expected empty JSON object {}, actual: " + response.asString());
    }
}
