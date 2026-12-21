package org.example.tests;

import io.restassured.response.Response;
import org.example.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasSize;

public class UsersListApiTest extends BaseApiTest {

    @Test
    public void getUsersPageShouldReturnExpectedMetaAndUsers() {
        int page = ConfigReader.getInt("users.page");
        int expectedPerPage = ConfigReader.getInt("expected.per.page");
        int expectedSize = ConfigReader.getInt("expected.data.size");
        String endpoint = ConfigReader.get("users.endpoint");

        Response response = given()
                .spec(reqSpec)
                .queryParam("page", page)
                .when()
                .get(endpoint)
                .then()
                .statusCode(200)
                .body("page", equalTo(page))
                .body("per_page", equalTo(expectedPerPage))
                .body("data", hasSize(expectedSize))
                .extract()
                .response();

        List<Map<String, Object>> users = response.jsonPath().getList("data");
        boolean hasValidUser = users.stream().anyMatch(user -> {
            Object lastName = user.get("last_name");
            Object avatar = user.get("avatar");
            return lastName != null && !lastName.toString().isBlank()
                    && avatar != null && !avatar.toString().isBlank();
        });

        Assert.assertTrue(hasValidUser, "Tidak ada user dengan last_name dan avatar yang valid.");
    }
}
