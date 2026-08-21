package payloads;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;
import com.github.javafaker.Faker;

import pojo.Address;
import pojo.Cart;
import pojo.CartProduct;
import pojo.Geolocation;
import pojo.Login;
import pojo.Name;
import pojo.Products;
import pojo.User;

public class Payload {
private static final Faker faker = new Faker();
private static final String categories[]= {"electronics","furniture","clothing","jewelry","beauty"};
private static final Random random =new  Random();



public static Products productPaylod() {

	 String name = faker.commerce().productName();
	 double price = Double.parseDouble(faker.commerce().price());
	 String description = faker.lorem().sentence();
	 String image = faker.internet().image();
	 String category = categories[random.nextInt(categories.length)];
		return new Products(name,price,description,image,category);
}

public static User userPayload() {
	String email = faker.internet().emailAddress();
	String userName = faker.name().username();
	String password = faker.internet().password();
	String phoneNumber = faker.phoneNumber().cellPhone();
	
	String firstName = faker.name().firstName();
	String lastName = faker.name().lastName();
	Name name = new Name(firstName,lastName);
	
	String city = faker.address().city();
	String street = faker.address().streetName();
	int number = random.nextInt(100);
	String zipcode = faker.address().zipCode();
	
	String lat = faker.address().latitude();
	String longi = faker.address().longitude();
	Geolocation geo = new Geolocation(lat, longi);
	Address add = new Address(city, street, number, zipcode, geo);
	

	User us = new User(email, userName, password, name, add, phoneNumber);
	return us;
}


public static Cart cartPayload(int userId) {
	List<CartProduct> products = new ArrayList<CartProduct>();
	int productId =random.nextInt(100);
	int quantity  =random.nextInt(10)+1;
	
	CartProduct  cartProduct = new CartProduct(productId,quantity);
	products.add(cartProduct);
	return new Cart(userId,new Date(),products);
}

public static Login loginPayload() {
	String username = faker.name().username();
	String password = faker.internet().password();
	return new Login(username,password);
}
}
