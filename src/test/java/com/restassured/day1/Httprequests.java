package com.restassured.day1;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.Test;

import java.util.HashMap;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import static io.restassured.RestAssured.given;

public class Httprequests {
    int id;
    @Test(priority = 1)
    public void getProducts(){
        given()
                .when()
                .get("https://fakestoreapi.com/products")
                .then()
                .statusCode(200)
                .log().all();
    }
    @Test(priority = 2)
    public void createProduct(){
        HashMap hashMap = new HashMap();
        hashMap.put("title", "karuna");
        hashMap.put("description", "dvk");
        id=given().contentType("application/json")
                .body(hashMap)
                .when().post("https://fakestoreapi.com/products")
                .jsonPath().getInt("id");
//                .then()
//                .statusCode(201)
//                .log().all();
    }
    @Test(priority = 3,dependsOnMethods = {"createProduct"})
    public void updateproduct(){
        HashMap hashMap = new HashMap();
        hashMap.put("title", "karuna");
        hashMap.put("description", "karaikudi");
        given().contentType("application/json")
                .body(hashMap)
                .when().put("https://fakestoreapi.com/products/" + id)
                .then()
               .statusCode(200)
               .log().all();

    }
    @Test(priority = 4, dependsOnMethods = {"createProduct"})
    public void deleteProduct(){

        given()
                .when()
                .delete("https://fakestoreapi.com/products/" + id)
                .then()
                .statusCode(200)
                .log().all();
    }

}









