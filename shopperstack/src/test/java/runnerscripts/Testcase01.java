package runnerscripts;

import org.testng.annotations.Test;

import genericscripts.basepage;

public class Testcase01 extends basepage
{
	@Test
     public void runMyTestcase()
     {
    	System.out.println(driver.getTitle()); 
    	System.out.println(driver.getCurrentUrl());
    }
}
