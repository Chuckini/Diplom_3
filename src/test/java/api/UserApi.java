package api;

import constants.Urls;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import testdata.TestUser;

import static io.restassured.RestAssured.given;

public class UserApi {

    public static void createUser(TestUser user) {
        RestAssured.baseURI = Urls.BASE_URL;

        given()
                .header("Content-Type", "application/json")
                .body("{\"email\":\"" + user.getEmail() + "\"," +
                        "\"password\":\"" + user.getPassword() + "\"," +
                        "\"name\":\"" + user.getName() + "\"}")
                .post("/api/auth/register")
                .then()
                .statusCode(200);
    }

    public static String loginAndGetToken(TestUser user) {
        RestAssured.baseURI = Urls.BASE_URL;

        Response response = given()
                .header("Content-Type", "application/json")
                .body("{\"email\":\"" + user.getEmail() + "\"," +
                        "\"password\":\"" + user.getPassword() + "\"}")
                .post("/api/auth/login");

        response.then().statusCode(200);

        // "accessToken": "Bearer xxxx"
        return response.jsonPath().getString("accessToken");
    }

    public static void deleteUser(String accessToken) {
        if (accessToken == null || accessToken.isEmpty()) return;

        RestAssured.baseURI = Urls.BASE_URL;

        given()
                .header("Authorization", accessToken)
                .delete("/api/auth/user")
                .then()
                .statusCode(202);
    }
}


