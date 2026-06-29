package work.jsonplaceholder;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import base.BaseTest;
import io.restassured.http.ContentType;
import pojo.Booking;
import pojo.BookingDates;

public class creatBookTest extends BaseTest {

	@Test
	public void createBooking() {
		setup();
		 // 1. CREATE OBJECT (POJO)
		BookingDates dates = new BookingDates();
		dates.setCheckin("2026-06-14");
		dates.setCheckout("2026-06-20");
		
		Booking booking=new Booking();
		booking.setFirstname("Miymoto");
		booking.setLastname("Musashi");
		booking.setTotalprice(99);
		booking.setDepositpaid(false);
		booking.setBookingdates(dates);
		booking.setAdditionalneeds("Breakfast");
		
		 // 2. SERIALIZATION (OBJECT → JSON)
		given()
		.contentType(ContentType.JSON)
		.body(booking)
		.log().all()
		.when()
		.post("/booking")
		.then()
//		.statusCode(201)
		.log().all()
		.extract()	//deserialization
		.as(Booking.class);
		;
		System.out.println(booking.getFirstname());
		
	}

}
