package org.example.tests;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.example.utils.ConfigReader;
import org.testng.annotations.BeforeClass;

public class BaseApiTest {
    protected RequestSpecification reqSpec;

    @BeforeClass
    public void setupApi() {
        RestAssured.baseURI = ConfigReader.get("reqres.base.url");
        reqSpec = new RequestSpecBuilder()
                .setAccept(ContentType.JSON)
                .setContentType(ContentType.JSON)
                .build();
    }
}
