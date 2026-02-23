package payloads;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;

import com.github.javafaker.Faker;

import pojo.Product;
import pojo.User;
import pojo.Address;
import pojo.Cart;
import pojo.CartProduct;
import pojo.Geolocation;
import pojo.Login;
import pojo.Name;
//import pojo.Name;

public class Payload {
	
	private static final Faker faker = new Faker();
	private static final Random random = new Random();
	private static final String[] categories = {"electronics", "furniture", "clothing", "books", "beauty"};
	
	//product
	public static Product productPayload() {
		
		String name = faker.commerce().productName();
		double price = Double.parseDouble(faker.commerce().price());
		String description = faker.lorem().sentence();
		String category = categories[random.nextInt(categories.length)];
		String imageUrl="https://i.pravatar.cc/100";
		
		new Product(name, price, description, imageUrl, category);
		return new Product(name, price, description, imageUrl, category);
				
	}
	
	
	//user
	
	/*
	 {
	    id:20,
	    email:String,
	    username:String,
	    password:String,
	    name:{
	        firstname:String,
	        lastname:String
	        },
	    address:{
	    city:String,
	    street:String,
	    number:Number,
	    zipcode:String,
	    geolocation:{
	        lat:String,
	        long:String
	        }
	    },
	    phone:String
	}
	 */
	public static User userPayload() {
		
		//name
		String firstname=faker.name().firstName();
		String lastname=faker.name().lastName();
				
		Name name=new Name(firstname,lastname);
		
		//location
		String lat=faker.address().latitude();
		String lng=faker.address().longitude();
		
		Geolocation location=new Geolocation(lat,lng);
		
	//Address
		
		String city=faker.address().city();
		String street=faker.address().streetName();
		int number=random.nextInt(100);
		String zipcode=faker.address().zipCode();
		Address address=new Address(city,street,number,zipcode,location);
		
		
		//User
		String email=faker.internet().emailAddress();
		String username=faker.name().username();
		String password=faker.internet().password();
		String phonenumber=faker.phoneNumber().cellPhone();
		
		User user=new User(email,username,password,name,address,phonenumber);
		
		return user;
		
		
		
	}
	//cart
	
	public static Cart cartPayload(int userId) {
        List<CartProduct> products = new ArrayList<>();
        
        
        // Adding one random product to the cart
        int productId = random.nextInt(100);
        int quantity = random.nextInt(10) + 1;
               
        CartProduct cartProduct= new CartProduct(productId, quantity);
        products.add(cartProduct);

        
        //new Date()  ----> Returns date like  Wed Feb 19 13:17:45 IST 202
        // We need to convert this to "yyyy-MM-dd" format in String 
        
        // SimpleDateFormat outputFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);// Define output date format
         //String date = outputFormat.format(new Date());//Converting to String
	    
        return new Cart(userId, new Date(), products);
	
	}
	//Login
	public static Login loginPayload()
	{
		String username=faker.name().username();
		String password=faker.internet().password();
		
		Login login=new Login(username,password);
		return login;
		
	}

}
