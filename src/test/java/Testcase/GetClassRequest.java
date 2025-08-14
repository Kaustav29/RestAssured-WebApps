package Testcase;
import java.io.FileNotFoundException;
import org.testng.annotations.Test;
import utilities.RestassuredUtilities;

public class GetClassRequest {

	RestassuredUtilities util =new RestassuredUtilities();
	
	@Test(priority=6)
	public void getclass() throws FileNotFoundException {
		util.viewBookingByClass();
		
	}
}
