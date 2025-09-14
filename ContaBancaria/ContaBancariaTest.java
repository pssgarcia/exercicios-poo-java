package ContaBancaria;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ContaBancariaTest {
    @Test
    public void testSaqueDentroDoSaldo() {
        ContaBancaria conta = new ContaBancaria(12345, "123.456.789-00", 100);
        conta.depositar(200);
        boolean resultado = conta.sacar(150);
        assertTrue(resultado);
        assertEquals(50, conta.getSaldo(), 0.01);
    }

    @Test
    public void testSaqueComLimite() {
        ContaBancaria conta = new ContaBancaria(12345, "123.456.789-00", 100);
        conta.depositar(200);
        boolean resultado = conta.sacar(250);
        assertTrue(resultado);
        assertEquals(-50, conta.getSaldo(), 0.01);
    }

    @Test
    public void testDepositoComSaldoNegativo() {
        ContaBancaria conta = new ContaBancaria(12345, "123.456.789-00", 100);
        conta.depositar(100);
        conta.sacar(150); // saldo fica -50
        conta.depositar(100); // deve descontar 3% de 50 = 1.5
        assertEquals(48.5, conta.getSaldo(), 0.01);
    }

    @Test
    public void testDepositoComSaldoPositivo() {
        ContaBancaria conta = new ContaBancaria(12345, "123.456.789-00", 100);
        conta.depositar(100);
        conta.depositar(50);
        assertEquals(150, conta.getSaldo(), 0.01);
    }

    @Test
    public void testGetSaldo() {
        ContaBancaria conta = new ContaBancaria(12345, "123.456.789-00", 100);
        assertEquals(0, conta.getSaldo(), 0.01);
        conta.depositar(200);
        assertEquals(200, conta.getSaldo(), 0.01);
    }

    @Test
    public void testSaqueAcimaDoLimite() {
        ContaBancaria conta = new ContaBancaria(12345, "123.456.789-00", 100);
        conta.depositar(100);
        boolean resultado = conta.sacar(250); // saldo + limite = 200
        assertFalse(resultado);
        assertEquals(100, conta.getSaldo(), 0.01);
    }
}
