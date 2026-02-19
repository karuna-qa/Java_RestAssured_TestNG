package day7;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;
public class Authentications {
    @Test
    void basicAuth(){
        given()
                .auth().basic("postman", "password")//in this line we can also use digest & Preemptive instead of using basic.
                .when()
                .get("https://postman-echo.com/basic-auth")
                .then()
                .statusCode(200)
                .body("authenticated", equalTo(true))
                .log().all();

    }
    @Test
    void testBearerToken(){


    }



}

