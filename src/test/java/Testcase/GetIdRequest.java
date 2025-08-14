package Testcase;

import java.io.FileNotFoundException;

import org.testng.annotations.Test;

import utilities.RestassuredUtilities;

public class GetIdRequest {

	RestassuredUtilities util =new RestassuredUtilities();

	@Test(priority=5)
	public void getId() throws FileNotFoundException {
		util.viewBookingById();
		
	}
}
