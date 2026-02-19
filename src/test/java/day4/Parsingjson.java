package day4;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;
public class Parsingjson {
    //@Test
    void testResponse(){
        given()
                .contentType("ContentType.JSON")
                .when()
                .get("http://localhost:3000/students")
                .then()
                .statusCode(200)
                .body("x[2].name", equalTo("kahul Verma"))
                .log().body();
    }
    //@Test
    /**Approach 2*/
    void testresponse(){
       Response response = given()
                .contentType("ContentType.JSON")
                .when()
                .get("http://localhost:3000/students");
       Assert.assertEquals(response.statusCode(), 200);
       String name=response.jsonPath().get("[2].name").toString();
       Assert.assertEquals(name, "Rahul Verma");
    }
    @Test
    void testtresponse(){
        Response response = given()
                .contentType("ContentType.JSON")
                .when()
                .get("http://localhost:3000/students");
        JSONObject jsonObject = new JSONObject(response.toString());
    }
}







