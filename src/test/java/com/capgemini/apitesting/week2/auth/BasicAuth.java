package com.capgemini.apitesting.week2.auth;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class BasicAuth {

	@Test
	public void main() {
		// TODO Auto-generated method stub
		
		RestAssured.given()
		.pathParam("user", "admin")
		.pathParam("passwd","pwd123")
		.auth().basic("admin", "pwd123")
	

		.when().get("https://httpbin.org/basic-auth/{user}/{passwd}")
		
		.then()
		.log().all();
	}

}
