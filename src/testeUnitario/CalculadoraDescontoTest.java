package testeUnitario;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculadoraDescontoTest {

    @Test
    void deveRetornarMesmoValorParaClienteComumComCompraMenorQue100() {
        // Arrange
        CalculadoraDesconto calculadora = new CalculadoraDesconto();


        // Act
        double resultado = calculadora.aplicarDesconto(50.0, false);

        // Assert
        assertEquals(50.0, resultado, 0.001);
    }

    @Test
    void deveAplicar10PorCentoDeDescontoParaClienteVip() {
        // Arrange
        CalculadoraDesconto calculadora = new CalculadoraDesconto();

        // Act
        double resultado = calculadora.aplicarDesconto(200.0, true);

        // Assert
        assertEquals(180.0, resultado, 0.001);
    }

    @Test
    void deveLancarExcecaoQuandoValorForNegativo() {
        // Arrange
        CalculadoraDesconto calculadora = new CalculadoraDesconto();

        // Act + Assert
        assertThrows(IllegalArgumentException.class,
                () -> calculadora.aplicarDesconto(-10.0, false));
    }
}