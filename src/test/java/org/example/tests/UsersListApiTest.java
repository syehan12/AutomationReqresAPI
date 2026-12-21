package org.example.tests;

import io.restassured.response.Response;
import org.example.utils.ConfigReader;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;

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
                .get(endpoint);

        int actualPage = response.jsonPath().getInt("page");
        int actualPerPage = response.jsonPath().getInt("per_page");
        List<Map<String, Object>> users = response.jsonPath().getList("data");

        ApiAssert.assertEquals("statusCode == 200", response.statusCode(), 200);
        ApiAssert.assertEquals("page == " + page, actualPage, page);
        ApiAssert.assertEquals("per_page == " + expectedPerPage, actualPerPage, expectedPerPage);
        ApiAssert.assertEquals("data.length == " + expectedSize, users.size(), expectedSize);

        boolean hasValidUser = users.stream().anyMatch(user -> {
            Object lastName = user.get("last_name");
            Object avatar = user.get("avatar");
            return lastName != null && !lastName.toString().isBlank()
                    && avatar != null && !avatar.toString().isBlank();
        });

        ApiAssert.assertTrue("at least one user has last_name and avatar", hasValidUser, "usersCount=" + users.size());
    }
}
