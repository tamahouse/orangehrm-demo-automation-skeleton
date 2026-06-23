package api.client;

import api.model.request.LoginDto;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.given;

public class ValidateClient {

    public static Response validate(RequestSpecification requestSpecification, LoginDto loginDto) {
    }
}
