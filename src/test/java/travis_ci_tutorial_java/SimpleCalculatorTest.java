package travis_ci_tutorial_java;

import java.util.*;

import static org.junit.Assert.*;
import org.junit.*;

public class SimpleCalculatorTest {
	@Test
	public void testAdd() {
		SimpleCalculator calc = new SimpleCalculator();
		assertEquals(calc.add(1, 1), 2);
	}


@Test
public void testSubtract() {
    SimpleCalculator calc = new SimpleCalculator();
    assertEquals(3, calc.subtract(5, 2));
}

@Test
public void testMultiply() {
    SimpleCalculator calc = new SimpleCalculator();
    assertEquals(12, calc.multiply(3, 4));
}

@Test
public void testDivide() {
    SimpleCalculator calc = new SimpleCalculator();
    assertEquals(4, calc.divide(8, 2));
}

@Test(expected = ArithmeticException.class)
public void testDivideByZero() {
    SimpleCalculator calc = new SimpleCalculator();
    calc.divide(8, 0);
    
}}