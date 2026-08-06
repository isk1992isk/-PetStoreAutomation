package api.test;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.Test;

import api.enpoints.UserEndPoints;
import api.payloads.User;
import api.utilities.DataProviders;
import io.restassured.response.Response;

public class DDTests {
	
	User userPayload;
	
	@Test(priority=1,dataProvider = "Data", dataProviderClass = DataProviders.class)
	public void testPostUser(String UserId, String UserName, String FirstName, String LastName, String Email, String Password, String Phone) {
		//Write code to send post request
		
		userPayload.setId(Integer.parseInt(UserId));
		userPayload.setUsername(UserName);
		userPayload.setFirstName(FirstName);
		userPayload.setLastName(LastName);
		userPayload.setEmail(Email);
		userPayload.setPassword(Password);
		userPayload.setPhone(Phone);
		
		
		Response responce =UserEndPoints.creatUser(userPayload);
		//responce.then().log().all();
		AssertJUnit.assertEquals(responce.getStatusCode(), 200);
		
	
	}
	@Test(priority=2, dataProvider = "UserNames", dataProviderClass = DataProviders.class)
	public void testDeleteUserByName(String username) {
		Response responce =UserEndPoints.deleteUser(username);
		responce.then().log().all();
		AssertJUnit.assertEquals(responce.getStatusCode(), 200);
		
	}
	

}
