package test.java.com.example;

public class ArithmeticTest {

    @Test
    public void testAddition() {
        assertEquals(5, add(2, 3));
    }

    @Test
    public void testSubtraction() {
        assertEquals(1, subtract(3, 2));
            }
        
            private void assertEquals(int i, int subtract) {
                // TODO Auto-generated method stub
                throw new UnsupportedOperationException("Unimplemented method 'assertEquals'");
            }
        
            @Test
    public void testMultiplication() {
        assertEquals(6, multiply(2, 3));
    }

    @Test
    public void testDivision() {
        assertEquals(2, divide(6, 3));
    }

    // Basic arithmetic methods
    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int divide(int a, int b) {
        if (b == 0) throw new IllegalArgumentException("Division by zero");
        return a / b;
    }
}