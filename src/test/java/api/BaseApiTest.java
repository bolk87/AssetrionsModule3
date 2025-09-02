package api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import model.User;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import utils.Constants;

import java.sql.SQLException;

import static io.restassured.RestAssured.given;

public class BaseApiTest {

    @BeforeEach
    public void setup() {
        RestAssured.baseURI = Constants.BASE_URL;
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    protected RequestSpecification given() {
        return RestAssured.given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON);
    }

    public static String getToken(String username, String password) {
        RestAssured.baseURI = Constants.BASE_URL;

        return RestAssured.given().
                body(new User(username, password)).contentType(ContentType.JSON).
                when().
                post("/login").jsonPath().getString("token");
    }
}