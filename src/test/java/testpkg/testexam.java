package testpkg;

import org.testng.annotations.Test;

public class testexam extends Basepkg.baseexam {

	@Test(priority=1)
	public void gettitle()
	{
		String title=pg.gettitle();
		System.out.println(title);
	}
	@Test(priority=2)
	public void login() {
		pg.login();
	}
	@Test(priority=3)
	public void finddistrict() {
		pg.finddistrict();
	}
	@Test(priority=4)
	public void viewdetails() {
		pg.viewdetails();
	}
	@Test(priority=5)
	public void sendmsg() {
		pg.quickcontact();
	}	
	@Test(priority=6)
	public void logodisplayed()
	{
		pg.logodisplayed();
	}
}
