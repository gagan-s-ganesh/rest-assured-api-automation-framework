package work.jsonplaceholder;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.Matchers.*;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;
import static io.restassured.module.jsv.JsonSchemaValidator.*;

import io.restassured.response.Response;

public class Crud {
	Response response;

	@Test(enabled = true)
	public void get() {

		response = given().when().get("https://dummyjson.com/c/2619-88dc-47f7-972b");
		response.then().statusCode(200).time(Matchers.lessThan(100l));
//		what all responses you can get or print 
				System.out.println(response.asPrettyString());
//				System.out.println(response.asString());
		System.out.println(response.getHeaders());
//				System.out.println(response.statusCode());
//				response.then().log().all();

	}

	@Test(enabled = false)
	public void getreq() {
		given()
		.baseUri("https://jsonplaceholder.typicode.com")
		.queryParam("postId", 1)
		.when()
		.get("/comments")
		.then()
		.statusCode(200)
		.time(Matchers.lessThan(100l))
				.header("Content-Type", "application/json; charset=utf-8")
				.body("name",hasItem(containsStringIgnoringCase("adipisci")))
//				.body("bookingdates.checkin", notNullValue())
				.extract()
				.response().prettyPrint();

	}

	@Test(enabled = false)
	public void schemaValidation() {
		given()
		.baseUri("https://jsonplaceholder.typicode.com")
		.queryParam("postId", 1)
		.when()
		.get("/comments")
		.then()
		.statusCode(200)
		.body(matchesJsonSchemaInClasspath("comments-schema.json"));
	}

	@Test(enabled = false)
	public void complexParsingAndValidation() {
		given()
		.baseUri("https://dummyjson.com/c/2619-88dc-47f7-972b")
		.when()
		.then() .log().body()
		.body("store.book.findAll { it.category == 'fiction' }.title", hasItems("Moby Dick", "Sword of Honour"));
//		body("store.book.findAll { it.price < 10 }.title", hasItems("Sayings of the Century", "Moby Dick"));
//		.body("store.book.findAll { it.category == 'fiction' }.price", hasItems(12.99f, 8.99f));
//		.body("store.book.findAll { it.category == 'fiction' }.author", hasItems("Herman Melville", "Evelyn Waugh"));
		
	}
}
