package com.capgemini.apitesting.week2.get;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class RequestBody_FromAMethod {

	public static void main(String[] args) {
		//PRE-Conditions
		RestAssured.given()
		.contentType(ContentType.JSON)
		.body(PayLoad.CreateProject())

		
		//HTTP Method
		.when()
		.post("http://49.249.28.218:8091/addProject")
		
		//Response Section
		.then()
		.log().all();
		}

}