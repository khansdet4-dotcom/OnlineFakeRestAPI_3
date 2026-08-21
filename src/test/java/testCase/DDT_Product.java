package testCase;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.notNullValue;
import java.util.Map;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import pojo.Products;
import routes.Routes;

public class DDT_Product extends BaseClass{
 
	
	@Test(dataProvider = "jsonDataProvider",dataProviderClass=utils.DataProviders.class)
	public void testAddNewProduct(Map<String,String> data) {
		String title = data.get("title");
		double price = Double.parseDouble(data.get("price"));
		String category =data.get("category");
		String description = data.get("description");
		String image = data.get("image");
		
		Products products= new Products(title,price,description,image,category);
		int product_id= given()
			      .contentType(ContentType.JSON)
			      .body(products)
			.when()
			      .post(Routes.CREATE_PRODUCT)
			.then()
			      .statusCode(201)
			      .log().body()
			      .body("id", notNullValue())
			    
			      .extract().response().jsonPath().getInt("id");
		          System.out.print(product_id);
		
		given()
		     .pathParam("id", product_id)
	    .when()
	         .delete(Routes.DELETE_PRODUCT)
	    .then()
	         .statusCode(200);
		 System.out.print("Delete product id "+product_id);
		}
	}
