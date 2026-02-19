package api;

import constants.Urls;
import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import testdata.TestUser;

import static io.restassured.RestAssured.given;
import static org.apache.http.HttpStatus.*;

public class UserApi {

    private static final String REGISTER = "/api/auth/register";
    private static final String LOGIN = "/api/auth/login";
    private static final String USER = "/api/auth/user";

    @Step("Создать пользователя через API")
    public static void createUser(TestUser user) {
        RestAssured.baseURI = Urls.BASE_URL;

        given()
                .contentType(ContentType.JSON)
                .body(user) // ✅ сериализация
                .when()
                .post(REGISTER)
                .then()
                .statusCode(SC_OK);
    }

    @Step("Залогиниться и получить accessToken")
    public static String loginAndGetToken(TestUser user) {
        RestAssured.baseURI = Urls.BASE_URL;

        // для логина передаем только email + password
        TestUser creds = new TestUser(user.getEmail(), user.getPassword(), null);

        Response response = given()
                .contentType(ContentType.JSON)
                .body(creds) // ✅ сериализация
                .when()
                .post(LOGIN);

        response.then().statusCode(SC_OK);

        return response.then().extract().path("accessToken");
    }

    @Step("Удалить пользователя")
    public static void deleteUser(String accessToken) {
        if (accessToken == null || accessToken.isEmpty()) return;

        RestAssured.baseURI = Urls.BASE_URL;

        given()
                .header("Authorization", accessToken)
                .when()
                .delete(USER)
                .then()
                .statusCode(SC_ACCEPTED);
    }
}
