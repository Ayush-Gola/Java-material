package apptest;

import org.junit.Assert;
import org.junit.Test;

import app.Calc;

public class CalcTest {
	@Test
	public void addTest() {
		System.out.println("test for add method");
		Calc c=new Calc();
		int exResult=20;
		int acResult=c.add(10,10);
		
		Assert.assertEquals(exResult, acResult);
		
		int result =c.multiply(10,10);
		Assert.assertEquals(exResult, result);

	}
}
//when we want to test double datatype......at that time we should use a method which is accepting three arguments
//method signature------assertEquals(double expected,double actual,double delta)
//if we want to execute a task before every test then mark the task with annotation @Before
//if we want to execute a task after every test then mark the task with annotation @After
//@BeforeClass.....using this we can open connection with database before executing class ............method should be static 
//@AfterClass......using this we can open connection with database after  executing class ............method should be static 
