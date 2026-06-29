package work.jsonplaceholder;

import java.io.IOException;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.qameta.allure.testng.AllureTestNg;
import static io.restassured.RestAssured.*;
import base.BaseTest;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.qameta.allure.testng.AllureTestNg;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import pojo.Booking;
import pojo.BookingDates;
import utils.AllureManager;
import utils.DataProviders;
import utils.ExcelUtil;

public class createBookingExcel extends BaseTest {

	@Test(dataProvider = "bookingData", dataProviderClass = DataProviders.class)
	@Feature("Booking API")
	@Story("Create Booking")
	@Description("Create booking using Excel driven test data")
	@Severity(SeverityLevel.CRITICAL)
//	@Listeners ({AllureTestNg.class})
	public void creatBooking(int excelRow, String firstname, String lastname, String totalprice, String depositpaid,
			String checkin, String checkout, String additionalneeds, String expectedStatus) throws IOException {
		
		
		setup();

		// Read data from Excel
		BookingDates dates = new BookingDates();
		dates.setCheckin(checkin);
		dates.setCheckout(checkout);

		Booking booking = new Booking();
		booking.setFirstname(firstname);
		booking.setLastname(lastname);
		booking.setTotalprice((int) Double.parseDouble(totalprice));
		booking.setDepositpaid(Boolean.parseBoolean(depositpaid));
		booking.setBookingdates(dates);
		booking.setAdditionalneeds(additionalneeds);

		ObjectMapper mapper = new ObjectMapper();

		String requestJson = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(booking);

		AllureManager.request(requestJson);

		AllureManager.testData("firstname = " + firstname + "\nlastname = " + lastname + "\ntotalprice = " + totalprice
				+ "\ndepositpaid = " + depositpaid + "\ncheckin = " + checkin + "\ncheckout = " + checkout
				+ "\nadditionalneeds = " + additionalneeds);

		Allure.step("Send POST /booking request");

		Response response = given().contentType(ContentType.JSON).body(booking).when().post("/booking");
		response.then().log().all();

		AllureManager.response(response.asPrettyString());

		AllureManager.statusCode(String.valueOf(response.getStatusCode()));

		int actualStatus = response.getStatusCode();

		int bookingId = response.jsonPath().getInt("bookingid");

		Allure.step("Validate response status code");

		if (actualStatus == Integer.parseInt(expectedStatus)) {

			ExcelUtil.writeCellData("CreateBooking", excelRow, 10, String.valueOf(actualStatus));

			ExcelUtil.writeCellData("CreateBooking", excelRow, 11, String.valueOf(bookingId));

			ExcelUtil.writeCellData("CreateBooking", excelRow, 12, "PASS");

		} else {

			ExcelUtil.writeCellData("CreateBooking", excelRow, 10, String.valueOf(actualStatus));

			ExcelUtil.writeCellData("CreateBooking", excelRow, 11, "");

			ExcelUtil.writeCellData("CreateBooking", excelRow, 12, "FAIL");
		}

		System.out.println("firstname = " + firstname);
		System.out.println("lastname = " + lastname);
		System.out.println("totalprice = " + totalprice);
		System.out.println("depositpaid = " + depositpaid);
		System.out.println("checkin = " + checkin);
		System.out.println("checkout = " + checkout);
		System.out.println("additionalneeds = " + additionalneeds);

	}

}
