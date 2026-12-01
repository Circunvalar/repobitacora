package com.bitacora.infraestructura.archivos;

import com.bitacora.aplicacion.ErrorNegocio;
import com.bitacora.dominio.modelo.CsvLeido;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LecturaCsvTest {

    @Test
    void encabezadoConTabuladoresYDatosConPuntoYComa() {
        String texto = "customer_id\tcustomer_name\tcountry\ttel1\n"
                + "111;ANA;;3001234567\n"
                + "222;LUIS;;3007654321\n"
                + "333;PEDRO;;3001112222\n";
        CsvLeido csv = CarpetaLocalAdaptador.leerCsv(texto);
        assertEquals(3, csv.filas().size());
        assertEquals("ANA", csv.filas().get(0).get("customer_name"));
        assertEquals("3007654321", csv.filas().get(1).get("tel1"));
        assertEquals("", csv.filas().get(2).get("country"));
    }

    @Test
    void mismoSeparadorSigueIgual() {
        CsvLeido csv = CarpetaLocalAdaptador.leerCsv("id;nombre;tel1\r\n1;ANA, LA DE LA ESQUINA;3001234567\r\n\r\n2;LUIS;3007654321\r\n");
        assertEquals(2, csv.filas().size());
        assertEquals("ANA, LA DE LA ESQUINA", csv.filas().get(0).get("nombre"));
        assertEquals(';', csv.separador());
    }

    @Test
    void comillaSinCerrarSeExplica() {
        ErrorNegocio e = assertThrows(ErrorNegocio.class,
                () -> CarpetaLocalAdaptador.leerCsv("id;nombre;tel1\n1;\"ANA;3001234567\n2;LUIS;3007654321\n"));
        assertTrue(e.titulo().contains("comillas"));
    }
}
