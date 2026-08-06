package api.enpoints;
import static io.restassured.RestAssured.*;

import api.payloads.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

/*
 *Create user  https://petstore.swagger.io/v2/user
 * Get user (get) https://petstore.swagger.io/v2/user/{username}
 * Update user (put) https://petstore.swagger.io/v2/user/{username}
 * Delete user (delete) https://petstore.swagger.io/v2/user/{username}
 * 
 * created for CRUD operations on user module
 * 
 */
public class UserEndPoints {
	
	public static Response creatUser(User userPayload){
		
		Response response = given()
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.body(userPayload)
		.when()
		.post(Routes.post_url);
		
		return response;
	}



public static Response readUser(String username) {
	
		Response response = given()
		.pathParam("username", username)
		.when()
		.get(Routes.get_url);
		
		return response;
	}

public static Response updateUser(String username, User payload) {
	
		Response response = given()
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.pathParam("username", username)
		.body(payload)
		.when()
		.put(Routes.put_url);
		
		return response;
	}

public static Response deleteUser(String username) {
	
		Response response = given()
		.pathParam("username", username)
		.when()
		.delete(Routes.delete_url);
		
		return response;
	}

}
