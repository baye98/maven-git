package com.exemple;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/** Tests lancés automatiquement par Maven, donc par Jenkins, à chaque construction. */
class CalculatriceTest {

    @Test
    void additionne() {
        assertEquals(10, Calculatrice.additionner(6, 3));
    }

    @Test
    void soustrait() {
        assertEquals(3, Calculatrice.soustraire(6, 3));
    }

    @Test
    void multiplie() {
        assertEquals(18, Calculatrice.multiplier(6, 3));
    }

    @Test
    void divise() {
        assertEquals(2, Calculatrice.diviser(6, 3));
    }

    @Test
    void refuseLaDivisionParZero() {
        assertThrows(IllegalArgumentException.class, () -> Calculatrice.diviser(6, 0));
    }
}
