package com.testautomation.apitesting;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class getApiRequest {

	@Test
	public void getAllBookings() {
		Response response = 
		
		RestAssured
		.given()
		.contentType(ContentType.JSON)
		.baseUri("https://restful-booker.herokuapp.com/booking")
		.when()
		.get()
		.then()
		.assertThat()
		.statusCode(200)
		.statusLine("HTTP/1.1 200 OK")
		.header("Content-Type","application/json; charset=utf-8")
		.extract()
		.response();
		System.out.println(response.prettyPrint());
		
//		Assert.assertTrue(response.getBody().asString().contains("bookingid"));
	}
}
