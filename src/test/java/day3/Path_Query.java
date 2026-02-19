package day3;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.Test;

import java.util.HashMap;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;

public class Path_Query {
    //https://reqres.in/api/users?page=2&id=5
    @Test
    void testpathandquery(){
        given()
                .header("x-api-key", "reqres-free-v1")
                .pathParam("mypath", "users")
                .queryParam("page",2)
                .when()
                .get("https://reqres.in/api/{mypath}")
                .then()
                .statusCode(200)
                .log().all();

    }
}



