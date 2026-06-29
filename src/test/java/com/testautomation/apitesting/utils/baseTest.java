package com.testautomation.apitesting.utils;

import org.testng.annotations.BeforeMethod;

import io.restassured.RestAssured;

public class baseTest {

	@BeforeMethod
	public void beforeMethod() {
		RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();	

	}
}
