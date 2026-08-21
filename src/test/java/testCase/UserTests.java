package testCase;
import static org.hamcrest.Matchers.equalTo;
import org.testng.annotations.Test;
import static org.hamcrest.MatcherAssert.assertThat;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.Payload;
import pojo.Products;
import pojo.User;

import static org.hamcrest.Matchers.everyItem;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.notNullValue;
import static org.hamcrest.Matchers.is;
import java.util.List;

import static org.hamcrest.Matchers.greaterThan;
import org.testng.annotations.Test;

import routes.Routes;
public class UserTests extends BaseClass{

	@Test
	public void testGetAllUsers() {
		
		given()		
		.when()
		      .get(Routes.GET_ALL_USERS)
		.then()
		      .statusCode(200)      
		      .contentType(ContentType.JSON)	
		      .log().body()
		      .body("size()", greaterThan(0));
	}
	@Test
	public void getUserById() {
	int userId = configReader.getIntProperty("userId");
		given()
		      .pathParam("id", userId)
		.when()
		      .get(Routes.GET_USERS_BY_ID)
		.then()
		       .statusCode(200)
		       .log().body()
		       .body("size()", greaterThan(0));
		      
	}
	
	@Test
	public void getLimitedUser() {
		int limit =configReader.getIntProperty("limit");
		given()
		      .pathParam("limit", limit)
		.when()
		      .get(Routes.GET_USERS_WITH_LIMIT)
		.then()
		       .statusCode(200)
		       .log().body()
		       .body("size()", equalTo(3));
	}
	
	@Test
	public void getUserDescOrder() {
		Response response = given()
		      .pathParam("order", "desc")
		.when()
		      .get(Routes.GET_USERS_SORTED)
		.then()
		       .statusCode(200)
		       .log().body()
		       .extract().response();
		List<Integer> allIds = response.jsonPath().getList("id",Integer.class);
		assertThat(isSortedDesc(allIds),is(true));
	}
	@Test
	public void getUserAscOrder() {
		Response response = given()
		       .pathParam("order", "asc")
		.when()
		      .get(Routes.GET_USERS_SORTED)
		.then()
		       .statusCode(200)
		       .log().body()
		       .extract().response();
		List<Integer> allIds = response.jsonPath().getList("id",Integer.class);
		assertThat(isSortedAscending(allIds),is(true));
	}
	
	@Test
	public void testCreateUser() {
		User newUser =Payload.userPayload();
		int id =given()
		      .contentType(ContentType.JSON)
		      .body(newUser)
		.when()
		      .post(Routes.CREATE_USER)
		.then()
		      .statusCode(201)
		      .log().body()
		      .body("id",notNullValue())
		      .extract().jsonPath().getInt("id");
	}
	
	@Test
	public void testUpdateUser() {
		int userId = configReader.getIntProperty("userId");
		User updateUserPayload = Payload.userPayload();
		given()
		.pathParam("id", userId)
		      .contentType(ContentType.JSON)
		      .body(updateUserPayload)
		.when()
		      .put(Routes.UPDATE_USER)
		.then()
		      .statusCode(200)
		      .log().body()
              .body("username", equalTo(updateUserPayload.getUsername()));	      
	}
	
	@Test
	public void testDeleteUser() {
		int userId = configReader.getIntProperty("userId");
		given()
		      .pathParam("id", userId)
		.when()
		      .delete(Routes.DELETE_USER)
		.then()
		      .statusCode(200);
		      
	}
}
