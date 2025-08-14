package Testcase;

import java.io.FileNotFoundException;

import org.testng.annotations.Test;

import utilities.RestassuredUtilities;

public class TokenRequest {

	
	RestassuredUtilities util =new RestassuredUtilities();
    
	@Test(priority=2)
	public void post1() throws FileNotFoundException {
		util.getAccessToken();
		
	}
}
