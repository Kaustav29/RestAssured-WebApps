package Testcase;

import java.io.FileNotFoundException;

import org.testng.annotations.Test;

import utilities.RestassuredUtilities;

public class DeleteIdRequest {

	RestassuredUtilities util =new RestassuredUtilities();
	
	@Test(priority=7)
	public void deleteId() throws FileNotFoundException {
		util.deleteBookingById();
		
	}
}
