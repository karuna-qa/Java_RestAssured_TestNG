package day2;
import groovy.json.JsonToken;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.Test;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
public class DiffWaystoCreatePost {
    private static final Logger log = LoggerFactory.getLogger(DiffWaystoCreatePost.class);

    //Using Hashmap
    //@Test
    void testHashmap(){
        HashMap map = new HashMap();
        map.put("name","karuna");
        map.put("grade","B");
        String subarr[]={"java","python"};
                map.put("subjects", subarr);
                given()
                        .contentType("application/json")
                        .body(map)
                        .when()
                        .post("http://localhost:3000/students")
                        .then()
                        .statusCode(201)
                        .log().all();
    }
    //@Test
    void testpojo(){
        Pojo_postreq data=new Pojo_postreq();
        data.setName("praba");
        data.setGrade("u");
        String subarr[]={"java","java"};
        data.setSubjects(subarr);
        given()
                .contentType("application/json")
                .body(data)
                .when()
                .post("http://localhost:3000/students")
                .then().statusCode(201).log().all();
    }
    @Test
    void externalFile() throws FileNotFoundException {
        File file = new File("C:\\Users\\sivar\\Automation Testing\\RestAssured_Learning\\sample.json");
        FileReader fileReader = new FileReader(file);
        JSONTokener jsonTokener = new JSONTokener(fileReader);
        JSONObject data=new JSONObject(jsonTokener);

        given()
                .contentType("application/json")
                .body(data.toString())
                .when()
                .post("http://localhost:3000/students")
                .then()
                .statusCode(201)
                .log().all();
    }
}





