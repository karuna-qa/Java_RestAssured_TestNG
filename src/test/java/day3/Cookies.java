package day3;
import io.restassured.response.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;
public class Cookies {
    //@Test
    void testCookies(){
        given()
                .when()
                .get("https://www.google.com/")
                .then()
                .log().all();
    }
    @Test
    void getCookies(){
        Response response = given()
                .when()
                .get("https://www.google.com/");
//        String cookie_value=response.getCookie("AEC");
//        System.out.println("This is the value of the cookie"+cookie_value);

        //get all cookies
        Map<String,String> cookies_values=response.getCookies();
        for(String k:cookies_values.keySet()){
            String cookie_values=response.getCookie(k);
            System.out.println(cookies_values);
        }
    }




}
