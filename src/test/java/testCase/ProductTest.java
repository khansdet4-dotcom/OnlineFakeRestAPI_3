package testCase;
import static org.hamcrest.Matchers.equalTo;
import org.testng.annotations.Test;
import static org.hamcrest.MatcherAssert.assertThat;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.Payload;
import pojo.Products;

import static org.hamcrest.Matchers.everyItem;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.notNullValue;
import static org.hamcrest.Matchers.is;
import java.util.List;

import static org.hamcrest.Matchers.greaterThan;
import org.testng.annotations.Test;

import routes.Routes;
public class ProductTest extends BaseClass{
 Products product = Payload.productPaylod();
	@Test
	public void testGetAllProducts() {
		given()
		
		.when()
		      .get(Routes.GET_ALL_PRODUCT)
		.then()
		      .statusCode(200)
		      .body("size()", greaterThan(0))
		      .log().body();
	}
	
	@Test
	public void getProductByID() {
		int productId =configReader.getIntProperty("productId");
		given()
		      .pathParam("id", productId)
		.when()
		      .get(Routes.GET_PRODUCT_BY_ID)
		.then()
		      .statusCode(200);
	}
	
	@Test
	public void getLinitedProduct() {
		given()
		      .pathParam("limit", 3)
		.when()
		      .get(Routes.GET_PRODUCTS_WITH_LIMIT)
		.then()
		      .statusCode(200)
		      .log().all()
		      .body("size()", equalTo(3));
	}
	@Test
	public void getProductSorted() {
		Response response=given()
		      .pathParam("order", "desc")
		.when()
		      .get(Routes.GET_PRODUCT_SORTED)
		.then()
		      .statusCode(200)
		      .log().all()
		      .extract().response();
		List<Integer> productIds = response.jsonPath().getList("id",Integer.class);
		 	 	assertThat( isSortedDesc(productIds),is(true));
		 	 	 
	}
	@Test
	public void getProductDescSorted() {
		Response response=given()
		      .pathParam("order", "desc")
		.when()
		      .get(Routes.GET_PRODUCT_SORTED)
		.then()
		      .statusCode(200)
		      .log().all()
		      .extract().response();
		      
		List<Integer> productIds = response.jsonPath().getList("id",Integer.class);
		 	 	assertThat( isSortedDesc(productIds),is(true));
		 	 	 
	}
	@Test
	public void getProductSortedAsc() {
		Response response=given()
		      .pathParam("order", "asc")
		.when()
		      .get(Routes.GET_PRODUCT_SORTED)
		.then()
		      .statusCode(200)
		      .log().all()
		      .extract().response();
		List<Integer> productIds = response.jsonPath().getList("id",Integer.class);
		 	 	assertThat( isSortedAscending(productIds),is(true));
		 	 	 
	}
	
	@Test
	public void getAllCategory() {
		given()
		
		.when()
		      .get(Routes.GET_ALL_CATEGORIES)
		.then()
		       .statusCode(200)
		       .log().all()
		       .body("size()", greaterThan(0));
	}
	@Test
	public void getProductByCategory() {
		given()
		      .pathParam("category", "electronics")
		.when()
		      .get(Routes.GET_PRODUCTS_BY_CATEGORY)
		.then()
		       .statusCode(200)
		       .log().all()
		       .body("size()", greaterThan(0))
		       .body("category", everyItem(notNullValue()))
		       .body("category", everyItem(equalTo("electronics")));
	}
	
	@Test
	public void createProduct() {
	Products products= Payload.productPaylod();
	int product_id= given()
		      .contentType(ContentType.JSON)
		      .body(product)
		.when()
		      .post(Routes.CREATE_PRODUCT)
		.then()
		      .statusCode(201)
		      .log().body()
		      .body("id", notNullValue())
		    
		      .extract().response().jsonPath().getInt("id");
	System.out.print(" bbbbbb.....  "+product_id);
	}
	
	@Test
	public void updateProduct() {
	int productId = configReader.getIntProperty("productId");
	
		given()
		      .pathParam("id", productId)
		      .body(product)
		      .contentType(ContentType.JSON)
		.when()
		      .put(Routes.UPDATE_PRODUCT)
		.then()
		      .statusCode(200)
		      .log().body();
		      
	}
	
	@Test
	public void deleteProduct() {
		int productId =configReader.getIntProperty("productId");
		
		given()
		      .pathParam("id", productId)     
		.when()
		      .delete(Routes.DELETE_PRODUCT)
		.then()
		       .statusCode(200);
	}
	
}
