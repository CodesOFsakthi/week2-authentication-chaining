package com.capgemini.apitesting.week2.get;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class GetActivity {

	@Test
	public void main() {
		// TODO Auto-generated method stub
		RestAssured.given()
		
		.when()
		.get("https://fakerestapi.azurewebsites.net/api/v1/Activities")
		
		.then()
		.statusCode(200)
		.log().all();

	}

}
