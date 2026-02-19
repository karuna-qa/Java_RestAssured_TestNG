package day3;
import io.restassured.http.Header;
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
public class Headers {
   @Test
    void testHeaders(){
        given()
                .when()
                .get("https://www.google.com")
                .then()
                .header("Content-Type","text/html; charset=ISO-8859-1")
                .and()
                .header("Content-Encoding", "gzip")
                .and()
                .header("Server", "gws")
                .log().all();
    }
    //@Test
    void getinfoheaders(){
        Response response=given()
                .when()
                .get("https://www.google.com");
//        //to get single header value
////        String headervalue=response.getHeader("Content-Type");
////     System.out.println("This is the header value"+headervalue);
//to get multiple header info
//        io.restassured.http.Headers headers = response.getHeaders();
//        for(Header header:headers){
//            System.out.println(header.getName()+"        "+header.getValue());

        }





    }


