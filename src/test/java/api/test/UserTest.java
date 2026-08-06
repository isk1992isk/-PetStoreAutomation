package api.test;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.AssertJUnit;
import org.testng.annotations.BeforeClass;
import com.github.javafaker.Faker;

import api.enpoints.UserEndPoints;
import api.payloads.User;
import io.restassured.response.Response;


public class UserTest {
	
	
	Faker faker;
	User userPayload;
	public Logger logger;
	

	@BeforeMethod
	@BeforeClass
	public void setUp() {
		faker = new Faker();
		userPayload = new User();
		userPayload.setId(faker.idNumber().hashCode());
		userPayload.setUsername(faker.name().username());
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		userPayload.setPassword(faker.internet().password(5, 10));
		userPayload.setPhone(faker.phoneNumber().cellPhone());
		//userPayload.setUserStatus(0);		
		
		//loggs initialization
		logger=LogManager.getLogger(this.getClass());
}
	@Test(priority=1)
	public void testPostUser() {
		
		logger.info("***************Creating User******************");
		//Write code to send post request
		Response responce =UserEndPoints.creatUser(userPayload);
		responce.then().log().all();
		AssertJUnit.assertEquals(responce.getStatusCode(), 200);
		logger.info("***************User is Created******************");
	
	}
	@Test(priority=2)
	public void testGetUserByName() {
		logger.info("***************Reading User Info******************");
		Response responce =UserEndPoints.readUser(this.userPayload.getUsername());
		responce.then().log().all();
		AssertJUnit.assertEquals(responce.getStatusCode(), 200);
		logger.info("***************User Info is Displayed******************");
	}
	@Test(priority=3)
	public void testUpdateUserByName() {
		logger.info("***************Updating User Info******************");
		//update data using payload
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		Response responce =UserEndPoints.updateUser(this.userPayload.getUsername(), userPayload);
		responce.then().log().all();
		AssertJUnit.assertEquals(responce.getStatusCode(), 200);
		logger.info("***************User Info is Updated******************");
		logger.info("***************Checking Updated User Info******************");
		//checking data after update
		Response responceAfterUpdate =UserEndPoints.readUser(this.userPayload.getUsername());
		responceAfterUpdate.then().log().all();
		AssertJUnit.assertEquals(responceAfterUpdate.getStatusCode(), 200);
		logger.info("***************Updated User Info is Displayed******************");
	}
	
	@Test(priority=4)
	public void testDeleteUserByName() {
		logger.info("***************Deleting User Info******************");
		Response responce =UserEndPoints.deleteUser(this.userPayload.getUsername());
		responce.then().log().all();
		AssertJUnit.assertEquals(responce.getStatusCode(), 200);
		logger.info("***************User Info is Deleted******************");
		logger.info("***************Checking Deleted User Info******************");
		//checking data after delete
		Response responceAfterDelete =UserEndPoints.readUser(this.userPayload.getUsername());
		responceAfterDelete.then().log().all();
		AssertJUnit.assertEquals(responceAfterDelete.getStatusCode(), 404);
		logger.info("***************Deleted User Info is Not Found******************");
	}
}