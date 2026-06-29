package work.jsonplaceholder;

import org.testng.annotations.Test;

import com.testautomation.apitesting.utils.baseTest;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.module.jsv.JsonSchemaValidator.*;
import base.BaseTest;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import pojo.Booking;
import pojo.BookingDates;

public class Authentication extends BaseTest {

	@Test
	public void createToken() {
		setup();
		 // Step 1: Create Booking
		
		BookingDates dates = new BookingDates();
		dates.setCheckin("2026-06-14");
		dates.setCheckout("2026-06-20");
		
		Booking booking=new Booking();
		booking.setFirstname("ippo");
		booking.setLastname("makunouchi");
		booking.setTotalprice(99);
		booking.setDepositpaid(false);
		booking.setBookingdates(dates);
		booking.setAdditionalneeds("Breakfast");
		
		
		
		 Response createResponse =
	                given()
	                        .contentType(ContentType.JSON)
	                        .body(booking)
	                        .log().all()
	                .when()
	                        .post("/booking");

	        createResponse.then().log().all();
	        
	        int bookingId = createResponse.jsonPath().getInt("bookingid");
	        System.out.println("Booking ID: " + bookingId);
	        
		   // Step 2: Generate Token
		
		 String payload = "{"
	                + "\"username\":\"admin\","
	                + "\"password\":\"password123\""
	                + "}";
		 
	       Response authResponse =
	                given()
	                        .contentType(ContentType.JSON)
	                        .body(payload)
	                        .log().all()
	                .when()
	                        .post("/auth");

	        authResponse.then().log().all();
	        

	        String token = authResponse.jsonPath().getString("token");
	        System.out.println("Generated Token: " + token);
		
	     
	     // Step 3: Update Booking using Token
	        dates.setCheckin("2026-07-01");
	        dates.setCheckout("2026-07-10");

	        booking.setFirstname("Vijay");
//	        booking.setLastname("Surya");
	        booking.setTotalprice(500);
	        booking.setDepositpaid(true);
	        booking.setBookingdates(dates);
	        booking.setAdditionalneeds("Lunch");
	        
	        Response updateResponse =
	                given()
	                        .contentType(ContentType.JSON)
	                        .cookie("token", token)
	                        .body(booking)
	                        .log().all()
	                .when()
	                        .put("/booking/" + bookingId);

	        updateResponse.then().log().all();
	        
	       
	        
	     

	}

}
