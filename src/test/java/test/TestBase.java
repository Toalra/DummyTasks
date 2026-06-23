package test;

import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;

public class TestBase {
    @BeforeAll
    static void setup() {
        RestAssured.baseURI = "https://dummyjson.com";
        RestAssured.basePath = "/test/auth";
    }
}
