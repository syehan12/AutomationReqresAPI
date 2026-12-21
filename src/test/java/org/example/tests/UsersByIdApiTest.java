package org.example.tests;

import io.restassured.response.Response;
import org.example.utils.ConfigReader;
import org.testng.annotations.Test;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class UsersByIdApiTest extends BaseApiTest {

    @Test
    public void getExistingUserShouldReturn200AndValidData() {
        int userId = ConfigReader.getInt("valid.user.id");
        String expectedDomain = ConfigReader.get("expected.email.domain");
        String endpoint = ConfigReader.get("user.by.id.endpoint");

        Response response = given()
                .spec(reqSpec)
                .pathParam("userId", userId)
                .when()
                .get(endpoint);

        int actualId = response.jsonPath().getInt("data.id");
        String actualEmail = response.jsonPath().getString("data.email");

        ApiAssert.assertEquals("statusCode == 200", response.statusCode(), 200);
        ApiAssert.assertEquals("data.id == " + userId, actualId, userId);
        ApiAssert.assertContains("data.email contains " + expectedDomain, actualEmail, expectedDomain);
    }

    @Test
    public void getNonExistentUserShouldReturn404AndEmptyJson() {
        int userId = ConfigReader.getInt("invalid.user.id");
        String endpoint = ConfigReader.get("user.by.id.endpoint");

        Response response = given()
                .spec(reqSpec)
                .pathParam("userId", userId)
                .when()
                .get(endpoint);

        Map<?, ?> bodyMap = response.as(Map.class);

        ApiAssert.assertEquals("statusCode == 404", response.statusCode(), 404);
        ApiAssert.assertTrue("body is empty JSON {}", bodyMap.isEmpty(), "actual: " + response.asString());
    }
}
