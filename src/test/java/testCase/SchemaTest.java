package testCase;

import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.jsonschema.JsonSchema;

import static org.hamcrest.Matchers.equalTo;
import org.testng.annotations.Test;
import static org.hamcrest.MatcherAssert.assertThat;

import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import payloads.Payload;
import pojo.Products;
import routes.Routes;
import utils.ConfigReader;

import static org.hamcrest.Matchers.everyItem;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.notNullValue;
import static org.hamcrest.Matchers.is;
import java.util.List;

import static org.hamcrest.Matchers.greaterThan;
import org.testng.annotations.Test;
public class SchemaTest extends BaseClass{

	@Test
	public void testProductSchema() {
		int productId =configReader.getIntProperty("productId");
		given()
		      .pathParam("id", productId)
		.when()
		      .get(Routes.GET_PRODUCT_BY_ID)
		.then()
		      .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("productSchema.json"));
	}
	@Test
	public void testCartSchema() {
		int cartId = configReader.getIntProperty("cartId");
		given()
		      .pathParam("id", cartId)
		.when()
		       .get(Routes.GET_CARTS_BY_ID)
		.then()
		        .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("cartSchema.json"));
		
	}
	
	@Test
	public void testUserSchema() {
		int userId = configReader.getIntProperty("userId");
		given()
		      .pathParam("id", userId)
		.when()
		      .get(Routes.GET_USERS_BY_ID)
		.then()
		      .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("userSchema.json"));
	}
}
