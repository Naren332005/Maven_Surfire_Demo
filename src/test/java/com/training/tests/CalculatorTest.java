package com.training.tests;
import org.testng.Assert;
import org.testng.annotations.Test;
 
import com.trining.utils.Calculator;
 
public class CalculatorTest {
	
	Calculator calc = new Calculator();
	@Test
	
	public void testadd() {
		Assert.assertEquals(calc.add(10, 20), 30);
	}
	
	public void testmultiply() {
		Assert.assertEquals(calc.multiply(10, 2), 20);
	}
 
}