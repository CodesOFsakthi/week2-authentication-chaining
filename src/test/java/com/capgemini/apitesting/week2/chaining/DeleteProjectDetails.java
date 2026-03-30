package com.capgemini.apitesting.week2.chaining;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class DeleteProjectDetails {

    @Test(dependsOnMethods = "RequestChaining.APIChainingForNinzaHRM.createProject")
    public void deleteProjectById() {
        // Use the static variable from the first class
        String projectId = APIChainingForNinzaHRM.id;

        if (projectId == null) {
            throw new RuntimeException("Project ID is null. Make sure createProject() ran successfully.");
        }

        Response res = RestAssured.given()
                .pathParam("pid", projectId)
        .when()
                .delete("http://49.249.28.218:8091/project/{pid}");

        System.out.println("Delete response: " + res.prettyPrint());

        // Optional: verify status code
        int statusCode = res.getStatusCode();
        System.out.println("Status Code: " + statusCode);

        if (statusCode == 200) {
            System.out.println("Project deleted successfully: " + projectId);
        } else {
            System.out.println("Failed to delete project: " + projectId);
        }
    }
}