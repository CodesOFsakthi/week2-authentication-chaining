package com.capgemini.apitesting.week2.get;
import io.restassured.*;
import io.restassured.http.ContentType;

import java.util.HashMap;
public class RequestBody_AsHashMap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		HashMap<Object, Object> json_body =new HashMap<Object,Object>();
		json_body.put("createdBy","ABCDE");
		json_body.put("projectName","Hello123");
		json_body.put("status","Ongoing");
		json_body.put("teamSize","0");
		
		RestAssured.given()
		.contentType(ContentType.JSON)
		.body(json_body)
		
		
		.when()
		.post("http://49.249.28.218:8091/addProject")
		.then()
		.log().all();
	}
}

