package CalculadoraBasica;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraBasicaTest {
        
    @Test
    public void testSomarNumerosPositivos() {
        CalculadoraBasica calc = new CalculadoraBasica(5, 3);
        int resultado = calc.somar();
        assertEquals(8, resultado, "5 + 3 deve ser igual a 8");
    }
    
    @Test
    public void testSomarComNumeroNegativo() {
        CalculadoraBasica calc = new CalculadoraBasica(-5, 10);
        int resultado = calc.somar();
        assertEquals(5, resultado, "-5 + 10 deve ser igual a 5");
    }
        
    @Test
    public void testSubtrairNumerosPositivos() {
        CalculadoraBasica calc = new CalculadoraBasica(10, 3);
        int resultado = calc.subtrair();
        assertEquals(7, resultado, "10 - 3 deve ser igual a 7");
    }
    
    @Test
    public void testSubtrairResultadoNegativo() {
        CalculadoraBasica calc = new CalculadoraBasica(3, 10);
        int resultado = calc.subtrair();
        assertEquals(-7, resultado, "3 - 10 deve ser igual a -7");
    }
        
    @Test
    public void testMultiplicarNumerosPositivos() {
        CalculadoraBasica calc = new CalculadoraBasica(4, 5);
        int resultado = calc.multiplicar();
        assertEquals(20, resultado, "4 * 5 deve ser igual a 20");
    }
    
    @Test
    public void testMultiplicarComZero() {
        CalculadoraBasica calc = new CalculadoraBasica(7, 0);
        int resultado = calc.multiplicar();
        assertEquals(0, resultado, "7 * 0 deve ser igual a 0");
    }
        
    @Test
    public void testDividirNumerosPositivos() {
        CalculadoraBasica calc = new CalculadoraBasica(15, 3);
        int resultado = calc.dividir();
        assertEquals(5, resultado, "15 / 3 deve ser igual a 5");
    }
    
    @Test
    public void testDividirComResto() {
        CalculadoraBasica calc = new CalculadoraBasica(7, 2);
        int resultado = calc.dividir();
        assertEquals(3, resultado, "7 / 2 deve ser igual a 3 (divi  são inteira)");
    }
        
    @Test
    public void testDividirPorZero() {
        CalculadoraBasica calc = new CalculadoraBasica(10, 0);
        assertThrows(ArithmeticException.class, () -> {
            calc.dividir();
        }, "Divisão por zero deve lançar ArithmeticException");
    }
}
