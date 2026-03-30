package com.capgemini.apitesting.week2.chaining;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class GetProjectDetails {

    @Test(dependsOnMethods = "RequestChaining.APIChainingForNinzaHRM.createProject")
    public void getProjectById() {
        // Use the static variable from the first class
        String projectId = APIChainingForNinzaHRM.id;
        System.out.println(APIChainingForNinzaHRM.id);

//        if (projectId == null) {
//            throw new RuntimeException("Project ID is null. Make sure createProject() runs first.");
//        }

        Response res = RestAssured.given()
                .contentType(ContentType.JSON)
                .pathParam("pid", projectId)
        .when()
                .get("http://49.249.28.218:8091/project/{pid}");

        System.out.println("Project details response: " + res.prettyPrint());

        // Example: Extract specific fields
        String projectName = res.jsonPath().getString("projectName");
        String status = res.jsonPath().getString("status");

        System.out.println("Project Name: " + projectName);
        System.out.println("Status: " + status);
    }
}