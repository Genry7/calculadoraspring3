package cl.usm.calculadoraspring.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculadoraServiceTest {
    CalculadoraService calculadoraService;

    @BeforeEach
    void setUp() {
        calculadoraService = new CalculadoraService();
    }

    @Test
    void calcularSuma0k() {

        double res = calculadoraService.calcular("+",1,2);
        assertEquals(3,res);
    }
    @Test
    void calcularResta0k(){

        double res = calculadoraService.calcular("-",3,2);
        assertEquals(1,res);
    }
    @Test
    void calcularDividir0k(){

        double res = calculadoraService.calcular("/",4,2);
        assertEquals(2,res);
    }
    @Test
    void calcularMultiplicar0k(){

        double res = calculadoraService.calcular("*",4,2);
        assertEquals(8,res);
    }
    @Test
    void calcularDivisionNok(){

        Exception ex = assertThrows(NumberFormatException.class, ()->{
            double res = calculadoraService.calcular("/",5,0);
        });
    assertEquals("can't divide by zero", ex.getMessage());

    }
    @Test
    void calculadoraOptionNoK(){

        Exception ex = assertThrows(NumberFormatException.class, ()->{
           double res= calculadoraService.calcular("fake",0,0);
        });
        assertEquals("Invalid operation",ex.getMessage());
    }
}