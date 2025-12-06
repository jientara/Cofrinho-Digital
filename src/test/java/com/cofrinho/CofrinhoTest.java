package com.cofrinho;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CofrinhoTest {

    @Test
    public void adicionarERemoverDeveFuncionar() {
        Cofrinho c = new Cofrinho();
        Real r = new Real(10.0);
        c.adicionar(r);
        assertEquals(10.0, c.totalConvertido(), 0.0001);

        boolean removed = c.remover(r);
        assertTrue(removed);
        assertEquals(0.0, c.totalConvertido(), 0.0001);
    }

    @Test
    public void conversaoDeDolarEEuro() {
        Cofrinho c = new Cofrinho();
        Dolar d = new Dolar(2.0); // 2 * 5.0 = 10.0
        Euro e = new Euro(1.5);   // 1.5 * 6.0 = 9.0
        c.adicionar(d);
        c.adicionar(e);
        assertEquals(19.0, c.totalConvertido(), 0.0001);
    }
}
