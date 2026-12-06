import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class NumeroPrimoTest {

    @Test
    void probarNumerosPrimos() {
        assertTrue(NumeroPrimo.esPrimo(2));
        assertTrue(NumeroPrimo.esPrimo(7));
        assertTrue(NumeroPrimo.esPrimo(11));
    }

    @Test
    void probarNumerosNoPrimos() {
        assertFalse(NumeroPrimo.esPrimo(4));
        assertFalse(NumeroPrimo.esPrimo(8));
        assertFalse(NumeroPrimo.esPrimo(15));
    }

    @Test
    void probarCasosEspeciales() {
        assertFalse(NumeroPrimo.esPrimo(0));
        assertFalse(NumeroPrimo.esPrimo(1));
        assertFalse(NumeroPrimo.esPrimo(-3));
    }
}