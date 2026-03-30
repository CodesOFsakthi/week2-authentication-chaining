package com.capgemini.apitesting.week2.get;

public class PayLoad {
	
	public static String CreateProject() {
		return "{\r\n"
				+ "  \"createdBy\": \"ABCDE\",\r\n"
				+ "  \"projectName\": \"Pani\",\r\n"
				+ "  \"status\": \"ongoing\",\r\n"
				+ "  \"teamSize\": 0\r\n"
				+ "}";
	}

}