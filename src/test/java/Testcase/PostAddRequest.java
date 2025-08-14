package Testcase;

import org.testng.annotations.Test;

import utilities.RestassuredUtilities;

public class PostAddRequest {

	RestassuredUtilities util =new RestassuredUtilities();

	@Test(priority=3)
	public void add() throws Exception {
		util.createBookingsFromJsonFile("src/test/resources/testData/Bookings.json");
		
	}
}
