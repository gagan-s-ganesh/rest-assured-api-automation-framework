package com.testautomation.apitesting;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import com.testautomation.apitesting.utils.baseTest;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import net.minidev.json.JSONObject;

public class postApiRequest extends baseTest {	
	
	@Test
	public void createBooking() {
	
		
		//prepare request body (👇 we have 2 json object bcoz we have 2 jsonn body)
		JSONObject booking=new JSONObject();
		JSONObject bookingDates=new JSONObject();
		
		booking.put("firstname", "apiTesting");
		booking.put("lastname", "demo");
		booking.put("totalprice", 1000);
		booking.put("depositpaid", true);
		booking.put("additionalneeds", "breakfast");
		booking.put("bookingdates", bookingDates);
		
		bookingDates.put("checkin", "2018-01-01");
		bookingDates.put("checkout", "2019-01-01");
		
		Response response=
		
		RestAssured
		.given()
		.contentType(ContentType.JSON)
		.body(booking.toString())
		.baseUri("https://restful-booker.herokuapp.com/booking")
//		.log().all()   //.body..[all gets the request header details]
		.when()
		.post()
		.then()
		.assertThat().statusCode(200)
//		for response details 👇(check below) after then
//		.log().body()//[.HEADERS.ALL ETC ]
//		.log().ifValidationFails()//[In case the condition fails then only this prints ]
		.body("booking.firstname", Matchers.equalTo("apiTesting"))
		.body("booking.totalprice", Matchers.equalTo(1000))
		.body("booking.bookingdates.checkin", Matchers.equalTo("2018-01-01"))
		.extract()
		.response();
		int bookingId=response.path("bookingid");
		RestAssured
		.given()
		.contentType(ContentType.JSON)
		.pathParam("bookingID", bookingId)
		.baseUri("https://restful-booker.herokuapp.com/booking")
		.when()
		.get("{bookingID}")
		.then()
		.assertThat()
		.statusCode(200)
//		validating FN and LN
		.body("firstname", Matchers.equalTo("apiTesting"))
		.body("lastname", Matchers.equalTo("demo"));
		
	}

}
