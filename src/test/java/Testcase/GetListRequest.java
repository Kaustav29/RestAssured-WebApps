package Testcase;

import java.io.FileNotFoundException;

import org.testng.annotations.Test;

import utilities.RestassuredUtilities;

public class GetListRequest {

	RestassuredUtilities util =new RestassuredUtilities();
	

	@Test(priority=4)
	public void getList() throws FileNotFoundException {
		util.getBookings();
		
	}
}
