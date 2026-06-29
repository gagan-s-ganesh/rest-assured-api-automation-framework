package work.jsonplaceholder;

import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import io.restassured.response.Response;
import pojo.Booking;
import pojo.User;

public class GetUser extends BaseTest {
	@Test
	public void getUser() {
		setup();

		Response response = 
				given()
				.when()
				.get("/booking/1");
		
		// DESERIALIZATION
		
		Booking booking = response.as(Booking.class);
	      
		System.out.println(booking.getFirstname());
		System.out.println(booking.getLastname());
		System.out.println(booking.getTotalprice());

	    Assert.assertEquals(booking.getTotalprice(), 705);
        Assert.assertEquals(booking.getFirstname(), "Sally");
	}

}
