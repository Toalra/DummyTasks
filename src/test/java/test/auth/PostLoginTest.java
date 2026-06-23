package test.auth;

import io.restassured.http.ContentType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;

import test.TestBase;
import test.models.requests.UserAuthCredsReq;
import test.models.responses.UserDataResp;

import static test.auth.AuthVariables.*;
import static org.assertj.core.api.Assertions.assertThat;

public class PostLoginTest extends TestBase {

        @Test
        @DisplayName("Проверка авторизации пользователя")
        void authUserCheck() {
            UserAuthCredsReq authCredsBody= new UserAuthCredsReq(
                    "emilys",
                    "emilyspass"
            );
            UserDataResp userDataBody =
                    given()
                            .contentType(ContentType.JSON)
                            .body(authCredsBody)
                            .when()
                            .post("/login")
                            .then()
                            .log().all()
                            .statusCode(200)
                            .extract()
                            .as(UserDataResp.class);

            getId = userDataBody.id();
            getUsername = userDataBody.username();
            getEmail = userDataBody.email();
            getFirstname = userDataBody.firstName();
            getLastname = userDataBody.lastName();
            getGender = userDataBody.gender();
            getImage = userDataBody.image();
            getAccessToken = userDataBody.accessToken();
            getRefreshToken = userDataBody.refreshToken();

            assertThat(userDataBody.id()).isEqualTo(getId);
            assertThat(userDataBody.username()).isEqualTo(getUsername);

        }
}
