package testCase;
import static org.hamcrest.Matchers.equalTo;
import org.testng.annotations.Test;
import static org.hamcrest.MatcherAssert.assertThat;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.Payload;
import pojo.Login;
import pojo.Products;
import routes.Routes;

import static org.hamcrest.Matchers.everyItem;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.notNullValue;
import static org.hamcrest.Matchers.is;
import java.util.List;

import static org.hamcrest.Matchers.greaterThan;
import org.testng.annotations.Test;
public class LoginTest extends BaseClass{

	@Test
	public void testInvalidLoginTest() {
		Login loginpayload=Payload.loginPayload();
		given()
		      .contentType(ContentType.JSON)
		      .body(loginpayload)
		.when()
		      .post(Routes.AUTH_LOGIN)
		.then()
		      .statusCode(401)
		      .log().body()
		      .body(equalTo("username or password is incorrect"));
	}
	
	@Test
	public void testValidLoginTest() {
		String username =configReader.getStringProperty("username");
		String password =configReader.getStringProperty("password");
		Login lg = new Login(username,password);
		given()
		      .contentType(ContentType.JSON)
		      .body(lg)
		.when()
		      .post(Routes.AUTH_LOGIN)
		.then()
		      .statusCode(201)
		      .body("token", notNullValue());
	}
}
