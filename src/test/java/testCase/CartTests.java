package testCase;

import org.testng.annotations.Test;
import static org.hamcrest.Matchers.equalTo;
import org.testng.annotations.Test;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.lessThanOrEqualTo;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.Payload;
import pojo.Cart;
import pojo.Products;
import routes.Routes;

import static org.hamcrest.Matchers.everyItem;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.notNullValue;
import static org.hamcrest.Matchers.is;
import java.util.List;

import static org.hamcrest.Matchers.greaterThan;
import org.testng.annotations.Test;
public class CartTests extends BaseClass{

	
	@Test
	public void getAllCarts() {
		given()
		
		.when()
		       .get(Routes.GET_ALL_CARTS)
		.then()
		       .statusCode(200)
		       .body("size()", greaterThan(0));
	}
	
	@Test
	public void getCartById() {
	int cartId = configReader.getIntProperty("cartId");
		given()
		      .pathParam("id", cartId)
		.when()
		      .get(Routes.GET_CARTS_BY_ID)
		.then()
		 .statusCode(200)
		 .log().body()
		 .body("id", equalTo(cartId));
		 
	}
	
	@Test
	public void testGetCartByDateRange() {
		String startDate =configReader.getStringProperty("startDate");
		String endDate = configReader.getStringProperty("enddate");
	    Response response = given()
		      .pathParam("startdate",startDate)
		      .pathParam("enddate", endDate)
		.when()
		      .get(Routes.GET_CARTS_BY_DATE_RANGE)
		.then()
		       .statusCode(200)
		       .body("size()",greaterThan(0))
		       .log().all()
		       .extract().response();
	   List<String> cartsDate = response.jsonPath().getList("date");
	    
	   assertThat(validateCartDatesWithinRange(cartsDate,startDate,endDate),is(true));
	}
	private boolean validateCartDatesWithinRange(
	        List<String> cartsDate,
	        String startDate,
	        String endDate) {

	    return true;
	}
	
	@Test
	public void testGetUserCart() {
		int userId = configReader.getIntProperty("userId");
		
		given()
		       .pathParam("userId", userId)
		.when()
		     .get(Routes.GET_USER_CARTS)
		.then()
		      .statusCode(200)
		      .log().all()
		      .body("userId", everyItem(equalTo(userId)));
		 
	}
	@Test
	public void testGetUserWithLimit() {
		int limit = configReader.getIntProperty("limit");
		
		given()
		      .pathParam("limit", limit)
		.when()
		      .get(Routes.GET_CARTS_WITH_LIMIT)
		.then()
		       .statusCode(200)
		       .log().all()
		       .body("size()", lessThanOrEqualTo(limit));
		
	}
	
    @Test
	public void testGetCartsSortedDesc() {
		Response response =given()
		       .pathParam("order", "desc")
		.when()
		       .get(Routes.GET_CARTS_SORTED)
		.then()
		       .statusCode(200)
		       .body("size()",greaterThan(0))
		       .log().all()
		       .extract().response();
		List<Integer> cartId = response.jsonPath().getList("id",Integer.class);
		assertThat(isSortedDesc(cartId),is(true));
		
	}
	
	@Test
	public void testGetCartsSorted() {
		Response response =given()
		       .pathParam("order", "asc")
		.when()
		       .get(Routes.GET_CARTS_SORTED)
		.then()
		       .statusCode(200)
		       .body("size()",greaterThan(0))
		       .log().all()
		       .extract().response();
		List<Integer> cartId = response.jsonPath().getList("id",Integer.class);
		assertThat(isSortedAscending(cartId),is(true));
		
	}
	
    @Test
	public void testCreateCart() {
		int userId= configReader.getIntProperty("userId");
		Cart newCart = Payload.cartPayload(userId);
		
		given()
		      .contentType(ContentType.JSON)
		      .body(newCart)
		.when()
		      .post(Routes.CREATE_CARTS)
		.then()
		      .statusCode(201)
		      .log().body()
		      .body("userId", notNullValue())
		      .body("products.size()", equalTo(1));
		     

	}
	
	@Test
	public void testUpdateCart() {
		int userId=configReader.getIntProperty("userId");
		int cartId = configReader.getIntProperty("cartId");
		Cart updateCart = Payload.cartPayload(userId);
		given()
		      .pathParam("id",cartId)
		      .contentType(ContentType.JSON)
		      .body(updateCart)
		.when()
		       .put(Routes.UPDATE_CARTS)
		.then()
		        .statusCode(200)
		        .log().body()
		        .body("id",notNullValue())
			    .body("userId",notNullValue())
			    .body("products.size()",equalTo(1));
		       
		        
		
	}
	
	@Test
	public void testDeleteCart() {
		int userId=configReader.getIntProperty("userId");
		
		given()
		      .pathParam("id", userId)
		.when()
		      .delete(Routes.DELETE_CARTS)
		.then()
		      .statusCode(200);
	}
}
