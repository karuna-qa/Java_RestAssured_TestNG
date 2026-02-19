package day5;

import io.restassured.module.jsv.JsonSchemaValidator;
import org.testng.annotations.Test;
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
public class JsonSchemavalidations {
    @Test
    void jsonSchema(){
        given()
                .when()
                .get("http://localhost:3000/students")
                .then()
                .assertThat().body(JsonSchemaValidator.matchesJsonSchemaInClasspath("studentSchema.json"));
    }
}



